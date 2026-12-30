package astrotibs.villagenames.village.modstructures.blueprint;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A building read from a text file in assets/villagenames/blueprints.
 *
 * File format, one instruction per line. Lines starting with # are comments:
 *   ground N      the layer at ground level: layers below it replace the ground, its cells are the first ones above it
 *   key C TOKEN   character C stands for the block TOKEN (see {@link BlueprintComponent} for the tokens)
 *   layer         starts the next layer, bottom to top. Its rows follow, back row first, front row (by the road) last
 *
 * Two characters are built in: _ leaves the world alone, and . is air.
 */
public class Blueprint
{
	/** One block of the palette: a kind and its arguments, split at the colons */
	public static class Token
	{
		public final String kind;
		public final String[] args;
		
		public Token(String text)
		{
			String[] parts = text.split(":");
			this.kind = parts[0];
			this.args = new String[parts.length-1];
			System.arraycopy(parts, 1, this.args, 0, this.args.length);
		}
		
		public String arg(int index, String fallback) {return index < this.args.length ? this.args[index] : fallback;}
		public int intArg(int index, int fallback) {return index < this.args.length ? Integer.parseInt(this.args[index]) : fallback;}
		public boolean hasArg(String value)
		{
			for (String arg : this.args) {if (arg.equals(value)) {return true;}}
			return false;
		}
	}
	
	private static final String FOLDER = "/assets/villagenames/blueprints/";
	private static final Map<String, Blueprint> CACHE = new HashMap<String, Blueprint>();
	
	public final int width, height, depth, groundLevel;
	/** Indexed by v (up), w (away from the road), u (rightward). Null leaves the world alone. */
	private final Token[][][] cells;
	
	private Blueprint(int groundLevel, List<List<String>> layers, Map<Character, Token> palette, String name)
	{
		this.groundLevel = groundLevel;
		this.height = layers.size();
		this.depth = layers.get(0).size();
		this.width = layers.get(0).get(0).length();
		this.cells = new Token[this.height][this.depth][this.width];
		
		for (int v=0; v<this.height; v++)
		{
			List<String> rows = layers.get(v);
			if (rows.size() != this.depth) {throw new IllegalArgumentException(name + ": layer " + v + " has " + rows.size() + " rows instead of " + this.depth);}
			for (int w=0; w<this.depth; w++)
			{
				String row = rows.get(this.depth-1-w);
				if (row.length() != this.width) {throw new IllegalArgumentException(name + ": layer " + v + " has a row of the wrong width: " + row);}
				for (int u=0; u<this.width; u++)
				{
					char c = row.charAt(u);
					if (c == '_') {continue;}
					Token token = palette.get(c);
					if (token == null) {throw new IllegalArgumentException(name + ": layer " + v + " uses the unknown key " + c);}
					this.cells[v][w][u] = token;
				}
			}
		}
	}
	
	public Token get(int u, int v, int w) {return this.cells[v][w][u];}
	
	/** The foundation pattern that VNComponent.establishFoundation expects */
	public String[] foundationPattern()
	{
		String[] pattern = new String[this.depth];
		for (int w=0; w<this.depth; w++)
		{
			StringBuilder row = new StringBuilder();
			for (int u=0; u<this.width; u++)
			{
				Token token = this.cells[0][w][u];
				row.append(token==null ? ' ' : token.kind.equals("path") ? 'P' : 'F');
			}
			pattern[this.depth-1-w] = row.toString();
		}
		return pattern;
	}
	
	/** @param name path inside the blueprints folder, without the extension */
	public static synchronized Blueprint load(String name)
	{
		Blueprint blueprint = CACHE.get(name);
		if (blueprint == null)
		{
			blueprint = read(name);
			CACHE.put(name, blueprint);
		}
		return blueprint;
	}
	
	private static Blueprint read(String name)
	{
		int groundLevel = 1;
		List<List<String>> layers = new ArrayList<List<String>>();
		Map<Character, Token> palette = new HashMap<Character, Token>();
		palette.put('.', new Token("air"));
		
		try (InputStream stream = Blueprint.class.getResourceAsStream(FOLDER + name + ".txt"))
		{
			if (stream == null) {throw new IllegalArgumentException("Missing village blueprint " + name);}
			BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
			String line;
			while ((line = reader.readLine()) != null)
			{
				line = line.trim();
				if (line.isEmpty() || line.startsWith("#")) {continue;}
				String[] words = line.split("\\s+");
				if (words[0].equals("ground")) {groundLevel = Integer.parseInt(words[1]);}
				else if (words[0].equals("key")) {palette.put(words[1].charAt(0), new Token(words[2]));}
				else if (words[0].equals("layer")) {layers.add(new ArrayList<String>());}
				else {layers.get(layers.size()-1).add(line);}
			}
		}
		catch (IOException e) {throw new IllegalStateException("Couldn't read the village blueprint " + name, e);}
		
		return new Blueprint(groundLevel, layers, palette, name);
	}
}
