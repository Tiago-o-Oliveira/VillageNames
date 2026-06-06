package astrotibs.villagenames.village;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import astrotibs.villagenames.config.GeneralConfig;
import astrotibs.villagenames.config.village.ModComponentConfigHandler;
import astrotibs.villagenames.config.village.VillageGeneratorConfigHandler;
import astrotibs.villagenames.integration.ModObjects;
import astrotibs.villagenames.integration.antiqueatlas.signposts.SignPost;
import astrotibs.villagenames.village.StructureVillageVN.StartVN;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertAnimalPen1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertAnimalPen2;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertArmorer1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertButcherShop1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertCartographerHouse1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertFarm1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertFarm2;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertFisher1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertFletcherHouse1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertLargeFarm1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertLibrary1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertMansion;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertMason1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertMediumHouse1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertMediumHouse2;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertShepherdHouse1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertSmallHouse1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertSmallHouse2;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertSmallHouse3;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertSmallHouse4;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertSmallHouse5;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertSmallHouse6;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertSmallHouse7;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertSmallHouse8;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertStreetDecor1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertStreetSubstitute1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertStreetSubstitute2;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertStreetSubstitute3;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertTannery1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertTemple1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertTemple2;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertToolSmith1;
import astrotibs.villagenames.village.biomestructures.DesertStructures.DesertWeaponsmith1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveAnimalPen1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveArmorerHouse1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveButcherShop1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveButcherShop2;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveCartographer1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveFisherCottage1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveFletcherHouse1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveLibrary1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveLibrary2;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveMansion;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveMasonsHouse1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveMediumHouse1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveMediumHouse2;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveShepherdsHouse1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveSmallHouse1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveSmallHouse2;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveSmallHouse3;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveSmallHouse4;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveSmallHouse5;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveSmallHouse6;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveSmallHouse7;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveSmallHouse8;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveStable1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveStable2;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveTannery1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveTemple1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveTemple2;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveToolSmith1;
import astrotibs.villagenames.village.biomestructures.GroveStructures.GroveWeaponsmith1;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleArmorerHouse;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleButcherShop;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleCartographerHouse1;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleCartographerHouse2;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleFisherCottage;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleFletcherHouse1;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleFletcherHouse2;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleLargeHouse;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleLibrary;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleMansion;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleMasonHouse;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleMediumHouse1;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleMediumHouse2;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleMediumHouse3;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleMediumHouse4;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleRoadAccent1;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleShepherdHouse;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleSmallHouse1;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleSmallHouse2;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleSmallHouse3;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleSmallHouse4;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleSmallHouse5;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleSmallHouse6;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleSmallHouse7;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleSmallHouse8;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleStable;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleSteppedFarm;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleStoneAnimalPen;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleStreetDecor;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleTamedFarm;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleTannery1;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleTannery2;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleTemple;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleToolSmithy1;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleToolSmithy2;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleWeaponSmithy;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleWildFarm;
import astrotibs.villagenames.village.biomestructures.JungleStructures.JungleWoodAnimalPen;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsAccessory1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsAnimalPen1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsAnimalPen2;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsAnimalPen3;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsArmorerHouse1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsBigHouse1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsButcherShop1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsButcherShop2;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsCartographer1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsFisherCottage1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsFletcherHouse1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsLargeFarm1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsLibrary1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsLibrary2;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsMansion;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsMasonsHouse1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsMediumHouse1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsMediumHouse2;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsMeetingPoint4;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsMeetingPoint5;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsShepherdsHouse1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsSmallFarm1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsSmallHouse1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsSmallHouse2;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsSmallHouse3;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsSmallHouse4;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsSmallHouse5;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsSmallHouse6;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsSmallHouse7;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsSmallHouse8;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsStable1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsStable2;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsStreetDecor1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsTannery1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsTemple3;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsTemple4;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsToolSmith1;
import astrotibs.villagenames.village.biomestructures.PlainsStructures.PlainsWeaponsmith1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaAnimalPen1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaAnimalPen2;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaAnimalPen3;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaArmorer1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaButchersShop1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaButchersShop2;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaCartographer1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaFisherCottage1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaFletcherHouse1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaLargeFarm1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaLargeFarm2;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaLibrary1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaMansion;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaMason1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaMediumHouse1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaMediumHouse2;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaShepherd1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaSmallFarm;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaSmallHouse1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaSmallHouse2;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaSmallHouse3;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaSmallHouse4;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaSmallHouse5;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaSmallHouse6;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaSmallHouse7;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaSmallHouse8;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaStreetDecor1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaStreetSubstitute1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaStreetSubstitute2;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaStreetSubstitute3;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaStreetSubstitute4;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaTannery1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaTemple1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaTemple2;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaToolSmith1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaWeaponsmith1;
import astrotibs.villagenames.village.biomestructures.SavannaStructures.SavannaWeaponsmith2;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyAnimalPen1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyAnimalPen2;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyArmorerHouse1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyArmorerHouse2;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyButchersShop1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyButchersShop2;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyCartographerHouse1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyFarm1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyFarm2;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyFisherCottage;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyFletcherHouse1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyLibrary1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyMansion;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyMasonsHouse1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyMasonsHouse2;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyMediumHouse1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyMediumHouse2;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyMediumHouse3;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyShepherdsHouse1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowySmallHouse1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowySmallHouse2;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowySmallHouse3;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowySmallHouse4;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowySmallHouse5;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowySmallHouse6;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowySmallHouse7;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowySmallHouse8;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyStreetDecor1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyTannery1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyTemple1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyToolSmith1;
import astrotibs.villagenames.village.biomestructures.SnowyStructures.SnowyWeaponSmith1;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampAnimalPen1;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampAnimalPen2;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampArmorerHouse;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampButcherShop;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampCartographerHouse;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampFisherCottage1;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampFisherCottage2;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampFletcherHouse;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampHorribleSecret;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampHutFarm;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampLargeHouse;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampLibrary;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampMansion;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampMasonHouse;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampMediumHouse1;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampMediumHouse2;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampShepherdHouse1;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampShepherdHouse2;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampSmallHouse1;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampSmallHouse2;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampSmallHouse3;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampSmallHouse4;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampSmallHouse5;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampStable;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampStreetDecor;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampTannery;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampTemple;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampToolSmithy;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampWeaponSmithy;
import astrotibs.villagenames.village.biomestructures.SwampStructures.SwampWildFarm;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaAnimalPen1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaArmorer2;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaArmorerHouse1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaButcherShop1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaCartographerHouse1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaFisherCottage1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaFletcherHouse1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaLargeFarm1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaLargeFarm2;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaLibrary1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaMansion;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaMasonsHouse1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaMediumHouse1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaMediumHouse2;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaMediumHouse3;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaMediumHouse4;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaShepherdsHouse1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaSmallFarm1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaSmallHouse1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaSmallHouse2;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaSmallHouse3;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaSmallHouse4;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaSmallHouse5;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaStreetDecor1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaTannery1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaTemple1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaToolSmith1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaWeaponsmith1;
import astrotibs.villagenames.village.biomestructures.TaigaStructures.TaigaWeaponsmith2;
import astrotibs.villagenames.village.modstructures.DragonQuestRespectMod;
import astrotibs.villagenames.village.modstructures.Growthcraft;
import astrotibs.villagenames.village.modstructures.ImmersiveEngineering;
import astrotibs.villagenames.village.modstructures.Rats;
import astrotibs.villagenames.village.modstructures.Thaumcraft;
import astrotibs.villagenames.village.modstructures.Witchery;
import cpw.mods.fml.common.registry.VillagerRegistry.IVillageCreationHandler;
import net.minecraft.block.Block;
import net.minecraft.util.MathHelper;
import net.minecraft.world.gen.structure.StructureVillagePieces.PieceWeight;
import net.minecraft.world.gen.structure.StructureVillagePieces.Start;

public class StructureCreationHandlers
{
	// Plains flower planter
	public static class PlainsAccessory1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsAccessory1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsAccessory1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsAccessory1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsAccessory1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains small animal pen
	public static class PlainsAnimalPen1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsAnimalPen1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsAnimalPen1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsAnimalPen1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsAnimalPen1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains large animal pen
	public static class PlainsAnimalPen2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsAnimalPen2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsAnimalPen2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsAnimalPen2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsAnimalPen2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains decorated animal pen
	public static class PlainsAnimalPen3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsAnimalPen3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsAnimalPen3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsAnimalPen3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsAnimalPen3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains armorer
	public static class PlainsArmorerHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsArmorerHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsArmorerHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsArmorerHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsArmorerHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains large house
	public static class PlainsBigHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsBigHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsBigHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsBigHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsBigHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}

	// Plains Butcher 1
	public static class PlainsButcherShop1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsButcherShop1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsButcherShop1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsButcherShop1.class;}

	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsButcherShop1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Butcher 2
	public static class PlainsButcherShop2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsButcherShop2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsButcherShop2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsButcherShop2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsButcherShop2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Cartographer 1
	public static class PlainsCartographer1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsCartographer1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsCartographer1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsCartographer1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsCartographer1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Fisher Cottage 1
	public static class PlainsFisherCottage1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsFisherCottage1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsFisherCottage1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsFisherCottage1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsFisherCottage1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Fletcher House 1
	public static class PlainsFletcherHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsFletcherHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsFletcherHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsFletcherHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsFletcherHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Large Farm 1
	public static class PlainsLargeFarm1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsLargeFarm1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsLargeFarm1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsLargeFarm1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsLargeFarm1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Library 1
	public static class PlainsLibrary1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsLibrary1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsLibrary1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsLibrary1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsLibrary1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Library 2
	public static class PlainsLibrary2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsLibrary2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsLibrary2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsLibrary2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsLibrary2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Mansion
	public static class PlainsMansion_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsMansion_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsMansion.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsMansion.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsMansion.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Mason House 1
	public static class PlainsMasonsHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsMasonsHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsMasonsHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsMasonsHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsMasonsHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Medium House 1
	public static class PlainsMediumHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsMediumHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsMediumHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsMediumHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsMediumHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Medium House 2
	public static class PlainsMediumHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsMediumHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsMediumHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsMediumHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsMediumHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Market 1
	public static class PlainsMeetingPoint4_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsMeetingPoint4_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsMeetingPoint4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsMeetingPoint4.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsMeetingPoint4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Market 2
	public static class PlainsMeetingPoint5_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsMeetingPoint5_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsMeetingPoint5.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsMeetingPoint5.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsMeetingPoint5.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Shepherd House
	public static class PlainsShepherdsHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsShepherdsHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsShepherdsHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsShepherdsHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsShepherdsHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Small Farm
	public static class PlainsSmallFarm1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsSmallFarm1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsSmallFarm1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsSmallFarm1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsSmallFarm1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Small House 1
	public static class PlainsSmallHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsSmallHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsSmallHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsSmallHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsSmallHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Small House 2
	public static class PlainsSmallHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsSmallHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsSmallHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsSmallHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsSmallHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Small House 3
	public static class PlainsSmallHouse3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsSmallHouse3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsSmallHouse3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsSmallHouse3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsSmallHouse3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Small House 4
	public static class PlainsSmallHouse4_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsSmallHouse4_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsSmallHouse4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsSmallHouse4.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsSmallHouse4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Small House 5
	public static class PlainsSmallHouse5_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsSmallHouse5_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsSmallHouse5.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsSmallHouse5.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsSmallHouse5.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Small House 6
	public static class PlainsSmallHouse6_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsSmallHouse6_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsSmallHouse6.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsSmallHouse6.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsSmallHouse6.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Small House 7
	public static class PlainsSmallHouse7_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsSmallHouse7_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsSmallHouse7.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsSmallHouse7.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsSmallHouse7.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Small House 8
	public static class PlainsSmallHouse8_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsSmallHouse8_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsSmallHouse8.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsSmallHouse8.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsSmallHouse8.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Cobblestone Stable
	public static class PlainsStable1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsStable1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsStable1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsStable1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsStable1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Terracotta Stable
	public static class PlainsStable2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsStable2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsStable2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsStable2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsStable2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Tannery
	public static class PlainsTannery1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsTannery1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsTannery1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsTannery1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsTannery1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Terracotta Temple
	public static class PlainsTemple3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsTemple3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsTemple3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsTemple3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsTemple3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Cobblestone Temple
	public static class PlainsTemple4_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsTemple4_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsTemple4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsTemple4.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsTemple4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Tool Smithy
	public static class PlainsToolSmith1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsToolSmith1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsToolSmith1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsToolSmith1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsToolSmith1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Weapon Smithy
	public static class PlainsWeaponsmith1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsWeaponsmith1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsWeaponsmith1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsWeaponsmith1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsWeaponsmith1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Road Decor
	public static class PlainsStreetDecor1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsStreetDecor1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(PlainsStreetDecor1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return PlainsStreetDecor1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return PlainsStreetDecor1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Small Animal Pen
	public static class DesertAnimalPen1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertAnimalPen1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertAnimalPen1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertAnimalPen1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertAnimalPen1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Covered Animal Pen
	public static class DesertAnimalPen2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertAnimalPen2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertAnimalPen2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertAnimalPen2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertAnimalPen2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Armorer House
	public static class DesertArmorer1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertArmorer1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertArmorer1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertArmorer1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertArmorer1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Butcher Shop
	public static class DesertButcherShop1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertButcherShop1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertButcherShop1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertButcherShop1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertButcherShop1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Cartographer House
	public static class DesertCartographerHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertCartographerHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertCartographerHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertCartographerHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertCartographerHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Small Farm
	public static class DesertFarm1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertFarm1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertFarm1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertFarm1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertFarm1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Large Farm
	public static class DesertFarm2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertFarm2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertFarm2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertFarm2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertFarm2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Fisher Cottage
	public static class DesertFisher1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertFisher1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertFisher1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertFisher1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertFisher1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Fletcher House
	public static class DesertFletcherHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertFletcherHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertFletcherHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertFletcherHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertFletcherHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Large Farm
	public static class DesertLargeFarm1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertLargeFarm1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertLargeFarm1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertLargeFarm1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertLargeFarm1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Library
	public static class DesertLibrary1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertLibrary1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertLibrary1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertLibrary1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertLibrary1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Mansion
	public static class DesertMansion_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertMansion_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertMansion.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertMansion.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertMansion.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Mason House
	public static class DesertMason1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertMason1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertMason1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertMason1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertMason1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Medium House
	public static class DesertMediumHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertMediumHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertMediumHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertMediumHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertMediumHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Big House
	public static class DesertMediumHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertMediumHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertMediumHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertMediumHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertMediumHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Shepherd House
	public static class DesertShepherdHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertShepherdHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertShepherdHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertShepherdHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertShepherdHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Small House 1
	public static class DesertSmallHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertSmallHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertSmallHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertSmallHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertSmallHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Small House 2
	public static class DesertSmallHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertSmallHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertSmallHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertSmallHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertSmallHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Small House 3
	public static class DesertSmallHouse3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertSmallHouse3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertSmallHouse3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertSmallHouse3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertSmallHouse3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Small House 4
	public static class DesertSmallHouse4_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertSmallHouse4_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertSmallHouse4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertSmallHouse4.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertSmallHouse4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Small House 5
	public static class DesertSmallHouse5_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertSmallHouse5_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertSmallHouse5.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertSmallHouse5.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertSmallHouse5.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Small House 6
	public static class DesertSmallHouse6_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertSmallHouse6_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertSmallHouse6.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertSmallHouse6.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertSmallHouse6.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Small House 7
	public static class DesertSmallHouse7_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertSmallHouse7_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertSmallHouse7.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertSmallHouse7.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertSmallHouse7.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Small House 8
	public static class DesertSmallHouse8_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertSmallHouse8_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertSmallHouse8.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertSmallHouse8.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertSmallHouse8.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Tannery 1
	public static class DesertTannery1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertTannery1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertTannery1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertTannery1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertTannery1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Temple 1
	public static class DesertTemple1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertTemple1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertTemple1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertTemple1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertTemple1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Temple 2
	public static class DesertTemple2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertTemple2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertTemple2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertTemple2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertTemple2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Tool Smithy
	public static class DesertToolSmith1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertToolSmith1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertToolSmith1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertToolSmith1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertToolSmith1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Weapon Smithy
	public static class DesertWeaponsmith1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertWeaponsmith1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertWeaponsmith1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertWeaponsmith1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertWeaponsmith1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Road Decor 1
	public static class DesertStreetDecor1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertStreetDecor1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertStreetDecor1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertStreetDecor1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertStreetDecor1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Road Terracotta Accent 1
	public static class DesertStreetSubstitute1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertStreetSubstitute1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertStreetSubstitute1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertStreetSubstitute1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertStreetSubstitute1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Road Terracotta Accent 2
	public static class DesertStreetSubstitute2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertStreetSubstitute2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertStreetSubstitute2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertStreetSubstitute2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertStreetSubstitute2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Road Decor 2
	public static class DesertStreetSubstitute3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernDesertStreetSubstitute3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DesertStreetSubstitute3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DesertStreetSubstitute3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DesertStreetSubstitute3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Animal Pen
	public static class TaigaAnimalPen1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaAnimalPen1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaAnimalPen1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaAnimalPen1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaAnimalPen1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Armorer Hut
	public static class TaigaArmorer2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaArmorer2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaArmorer2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaArmorer2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaArmorer2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Armorer House
	public static class TaigaArmorerHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaArmorerHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaArmorerHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaArmorerHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaArmorerHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Butcher Shop
	public static class TaigaButcherShop1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaButcherShop1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaButcherShop1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaButcherShop1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaButcherShop1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Cartographer House
	public static class TaigaCartographerHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaCartographerHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaCartographerHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaCartographerHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaCartographerHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Fisher Cottage
	public static class TaigaFisherCottage1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaFisherCottage1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaFisherCottage1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaFisherCottage1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaFisherCottage1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Fletcher House
	public static class TaigaFletcherHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaFletcherHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaFletcherHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaFletcherHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaFletcherHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Large Farm
	public static class TaigaLargeFarm1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaLargeFarm1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaLargeFarm1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaLargeFarm1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaLargeFarm1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Medium Farm
	public static class TaigaLargeFarm2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaLargeFarm2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaLargeFarm2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaLargeFarm2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaLargeFarm2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Library
	public static class TaigaLibrary1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaLibrary1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaLibrary1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaLibrary1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaLibrary1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Mansion
	public static class TaigaMansion_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaMansion_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaMansion.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaMansion.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaMansion.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Mason House
	public static class TaigaMasonsHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaMasonsHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaMasonsHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaMasonsHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaMasonsHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Medium House 1
	public static class TaigaMediumHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaMediumHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaMediumHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaMediumHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaMediumHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Medium House 2
	public static class TaigaMediumHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaMediumHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaMediumHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaMediumHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaMediumHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Medium House 3
	public static class TaigaMediumHouse3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaMediumHouse3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaMediumHouse3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaMediumHouse3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaMediumHouse3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Medium House 4
	public static class TaigaMediumHouse4_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaMediumHouse4_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaMediumHouse4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaMediumHouse4.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaMediumHouse4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Shepherd House 1
	public static class TaigaShepherdsHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaShepherdsHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaShepherdsHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaShepherdsHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaShepherdsHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Small Farm
	public static class TaigaSmallFarm1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaSmallFarm1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaSmallFarm1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaSmallFarm1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaSmallFarm1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Small House 1
	public static class TaigaSmallHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaSmallHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaSmallHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaSmallHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaSmallHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Small House 2
	public static class TaigaSmallHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaSmallHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaSmallHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaSmallHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaSmallHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Small House 3
	public static class TaigaSmallHouse3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaSmallHouse3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaSmallHouse3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaSmallHouse3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaSmallHouse3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Small House 4
	public static class TaigaSmallHouse4_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaSmallHouse4_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaSmallHouse4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaSmallHouse4.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaSmallHouse4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Small House 5
	public static class TaigaSmallHouse5_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaSmallHouse5_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaSmallHouse5.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaSmallHouse5.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaSmallHouse5.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Tannery
	public static class TaigaTannery1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaTannery1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaTannery1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaTannery1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaTannery1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Temple
	public static class TaigaTemple1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaTemple1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaTemple1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaTemple1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaTemple1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Tool Smith
	public static class TaigaToolSmith1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaToolSmith1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaToolSmith1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaToolSmith1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaToolSmith1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Weapon Smith House
	public static class TaigaWeaponsmith1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaWeaponsmith1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaWeaponsmith1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaWeaponsmith1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaWeaponsmith1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Weapon Smith Station
	public static class TaigaWeaponsmith2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaWeaponsmith2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaWeaponsmith2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaWeaponsmith2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaWeaponsmith2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Road Decor
	public static class TaigaStreetDecor1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernTaigaStreetDecor1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(TaigaStreetDecor1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return TaigaStreetDecor1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return TaigaStreetDecor1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Covered Animal Pen
	public static class SavannaAnimalPen1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaAnimalPen1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaAnimalPen1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaAnimalPen1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaAnimalPen1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Large Animal Pen
	public static class SavannaAnimalPen2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaAnimalPen2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaAnimalPen2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaAnimalPen2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaAnimalPen2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Medium Animal Pen
	public static class SavannaAnimalPen3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaAnimalPen3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaAnimalPen3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaAnimalPen3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaAnimalPen3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Armorer House
	public static class SavannaArmorer1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaArmorer1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaArmorer1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaArmorer1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaArmorer1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Butcher Shop 1
	public static class SavannaButchersShop1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaButchersShop1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaButchersShop1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaButchersShop1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaButchersShop1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Butcher Shop 2
	public static class SavannaButchersShop2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaButchersShop2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaButchersShop2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaButchersShop2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaButchersShop2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Cartographer House
	public static class SavannaCartographer1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaCartographer1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaCartographer1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaCartographer1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaCartographer1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Fisher Cottage
	public static class SavannaFisherCottage1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaFisherCottage1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaFisherCottage1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaFisherCottage1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaFisherCottage1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Fletcher House
	public static class SavannaFletcherHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaFletcherHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaFletcherHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaFletcherHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaFletcherHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Methodical Farm
	public static class SavannaLargeFarm1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaLargeFarm1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaLargeFarm1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaLargeFarm1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaLargeFarm1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Haphazard Farm
	public static class SavannaLargeFarm2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaLargeFarm2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaLargeFarm2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaLargeFarm2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaLargeFarm2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Library
	public static class SavannaLibrary1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaLibrary1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaLibrary1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaLibrary1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaLibrary1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Mansion
	public static class SavannaMansion_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaMansion_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaMansion.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaMansion.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaMansion.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Mason
	public static class SavannaMason1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaMason1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaMason1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaMason1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaMason1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Medium House 1
	public static class SavannaMediumHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaMediumHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaMediumHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaMediumHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaMediumHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Medium House 2
	public static class SavannaMediumHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaMediumHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaMediumHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaMediumHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaMediumHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Shepherd House
	public static class SavannaShepherd1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaShepherd1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaShepherd1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaShepherd1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaShepherd1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Small Farm
	public static class SavannaSmallFarm_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaSmallFarm_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaSmallFarm.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaSmallFarm.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaSmallFarm.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Small House 1
	public static class SavannaSmallHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaSmallHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaSmallHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaSmallHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaSmallHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Small House 2
	public static class SavannaSmallHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaSmallHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaSmallHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaSmallHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaSmallHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Small House 3
	public static class SavannaSmallHouse3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaSmallHouse3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaSmallHouse3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaSmallHouse3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaSmallHouse3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Small House 4
	public static class SavannaSmallHouse4_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaSmallHouse4_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaSmallHouse4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaSmallHouse4.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaSmallHouse4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Small House 5
	public static class SavannaSmallHouse5_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaSmallHouse5_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaSmallHouse5.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaSmallHouse5.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaSmallHouse5.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Small House 6
	public static class SavannaSmallHouse6_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaSmallHouse6_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaSmallHouse6.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaSmallHouse6.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaSmallHouse6.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Small House 7
	public static class SavannaSmallHouse7_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaSmallHouse7_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaSmallHouse7.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaSmallHouse7.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaSmallHouse7.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Small House 8
	public static class SavannaSmallHouse8_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaSmallHouse8_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaSmallHouse8.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaSmallHouse8.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaSmallHouse8.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Tannery 1
	public static class SavannaTannery1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaTannery1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaTannery1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaTannery1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaTannery1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Temple 1
	public static class SavannaTemple1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaTemple1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaTemple1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaTemple1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaTemple1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Temple 2
	public static class SavannaTemple2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaTemple2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaTemple2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaTemple2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaTemple2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Tool Smithy
	public static class SavannaToolSmith1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaToolSmith1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaToolSmith1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaToolSmith1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaToolSmith1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Weapon Smithy 1
	public static class SavannaWeaponsmith1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaWeaponsmith1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaWeaponsmith1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaWeaponsmith1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaWeaponsmith1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Weapon Smithy 2
	public static class SavannaWeaponsmith2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaWeaponsmith2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaWeaponsmith2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaWeaponsmith2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaWeaponsmith2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Road Decor
	public static class SavannaStreetDecor1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaStreetDecor1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaStreetDecor1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaStreetDecor1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaStreetDecor1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Roadside Farm 1
	public static class SavannaStreetSubstitute1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaStreetSubstitute1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaStreetSubstitute1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaStreetSubstitute1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaStreetSubstitute1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Roadside Farm 2
	public static class SavannaStreetSubstitute2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaStreetSubstitute2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaStreetSubstitute2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaStreetSubstitute2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaStreetSubstitute2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Roadside Farm 3
	public static class SavannaStreetSubstitute3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaStreetSubstitute3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaStreetSubstitute3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaStreetSubstitute3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaStreetSubstitute3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Roadside Farm 4
	public static class SavannaStreetSubstitute4_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSavannaStreetSubstitute4_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SavannaStreetSubstitute4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SavannaStreetSubstitute4.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SavannaStreetSubstitute4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Animal Pen 1
	public static class SnowyAnimalPen1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyAnimalPen1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyAnimalPen1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyAnimalPen1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyAnimalPen1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Animal Pen 2
	public static class SnowyAnimalPen2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyAnimalPen2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyAnimalPen2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyAnimalPen2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyAnimalPen2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Armorer House 1
	public static class SnowyArmorerHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyArmorerHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyArmorerHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyArmorerHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyArmorerHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Armorer House 2
	public static class SnowyArmorerHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyArmorerHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyArmorerHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyArmorerHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyArmorerHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Butcher House
	public static class SnowyButchersShop1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyButchersShop1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyButchersShop1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyButchersShop1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyButchersShop1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Butcher Igloo
	public static class SnowyButchersShop2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyButchersShop2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyButchersShop2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyButchersShop2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyButchersShop2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Cartographer House
	public static class SnowyCartographerHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyCartographerHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyCartographerHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyCartographerHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyCartographerHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Square Farm
	public static class SnowyFarm1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyFarm1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyFarm1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyFarm1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyFarm1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Patch Farm
	public static class SnowyFarm2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyFarm2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyFarm2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyFarm2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyFarm2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Fisher Cottage
	public static class SnowyFisherCottage_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyFisherCottage_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyFisherCottage.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyFisherCottage.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyFisherCottage.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Fletcher House
	public static class SnowyFletcherHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyFletcherHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyFletcherHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyFletcherHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyFletcherHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Library
	public static class SnowyLibrary1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyLibrary1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyLibrary1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyLibrary1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyLibrary1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Mansion
	public static class SnowyMansion_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyMansion_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyMansion.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyMansion.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyMansion.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Mason House 1
	public static class SnowyMasonsHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyMasonsHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyMasonsHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyMasonsHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyMasonsHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Mason House 2
	public static class SnowyMasonsHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyMasonsHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyMasonsHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyMasonsHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyMasonsHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Medium House 1
	public static class SnowyMediumHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyMediumHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyMediumHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyMediumHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyMediumHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Medium House 2
	public static class SnowyMediumHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyMediumHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyMediumHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyMediumHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyMediumHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Medium House 3
	public static class SnowyMediumHouse3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyMediumHouse3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyMediumHouse3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyMediumHouse3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyMediumHouse3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Shepherd House
	public static class SnowyShepherdsHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyShepherdsHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyShepherdsHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyShepherdsHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyShepherdsHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Small House 1
	public static class SnowySmallHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowySmallHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowySmallHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowySmallHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowySmallHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Small House 2
	public static class SnowySmallHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowySmallHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowySmallHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowySmallHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowySmallHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Small House 3
	public static class SnowySmallHouse3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowySmallHouse3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowySmallHouse3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowySmallHouse3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowySmallHouse3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Small House 4
	public static class SnowySmallHouse4_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowySmallHouse4_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowySmallHouse4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowySmallHouse4.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowySmallHouse4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Small House 5
	public static class SnowySmallHouse5_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowySmallHouse5_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowySmallHouse5.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowySmallHouse5.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowySmallHouse5.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Small House 6
	public static class SnowySmallHouse6_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowySmallHouse6_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowySmallHouse6.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowySmallHouse6.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowySmallHouse6.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Small House 7
	public static class SnowySmallHouse7_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowySmallHouse7_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowySmallHouse7.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowySmallHouse7.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowySmallHouse7.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Small House 8
	public static class SnowySmallHouse8_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowySmallHouse8_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowySmallHouse8.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowySmallHouse8.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowySmallHouse8.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Tannery
	public static class SnowyTannery1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyTannery1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyTannery1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyTannery1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyTannery1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Temple
	public static class SnowyTemple1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyTemple1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyTemple1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyTemple1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyTemple1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Tool Smith
	public static class SnowyToolSmith1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyToolSmith1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyToolSmith1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyToolSmith1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyToolSmith1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Weapon Smith
	public static class SnowyWeaponSmith1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyWeaponSmith1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyWeaponSmith1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyWeaponSmith1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyWeaponSmith1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Road Decor
	public static class SnowyStreetDecor1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSnowyStreetDecor1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SnowyStreetDecor1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SnowyStreetDecor1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SnowyStreetDecor1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Armorer House
	public static class JungleArmorerHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleArmorerHouse_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleArmorerHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleArmorerHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleArmorerHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Butcher Shop
	public static class JungleButcherShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleButcherShop_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleButcherShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleButcherShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleButcherShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Cartographer House 1
	public static class JungleCartographerHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleCartographerHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleCartographerHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleCartographerHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleCartographerHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Cartographer House 2
	public static class JungleCartographerHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleCartographerHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleCartographerHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleCartographerHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleCartographerHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Fisher Cottage
	public static class JungleFisherCottage_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleFisherCottage_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleFisherCottage.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleFisherCottage.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleFisherCottage.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Fletcher House 1
	public static class JungleFletcherHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleFletcherHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleFletcherHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleFletcherHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleFletcherHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Fletcher House 2
	public static class JungleFletcherHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleFletcherHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleFletcherHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleFletcherHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleFletcherHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Large House
	public static class JungleLargeHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleLargeHouse_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleLargeHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleLargeHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleLargeHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Library
	public static class JungleLibrary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleLibrary_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleLibrary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleLibrary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleLibrary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Mansion
	public static class JungleMansion_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleMansion_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleMansion.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleMansion.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleMansion.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Mason House
	public static class JungleMasonHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleMasonHouse_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleMasonHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleMasonHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleMasonHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Medium House 1
	public static class JungleMediumHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleMediumHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleMediumHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleMediumHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleMediumHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Medium House 2
	public static class JungleMediumHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleMediumHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleMediumHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleMediumHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleMediumHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Medium House 3
	public static class JungleMediumHouse3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleMediumHouse3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleMediumHouse3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleMediumHouse3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleMediumHouse3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Medium House 4
	public static class JungleMediumHouse4_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleMediumHouse4_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleMediumHouse4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleMediumHouse4.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleMediumHouse4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Shepherd House
	public static class JungleShepherdHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleShepherdHouse_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleShepherdHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleShepherdHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleShepherdHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Small House 1
	public static class JungleSmallHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleSmallHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleSmallHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleSmallHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleSmallHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Small House 2
	public static class JungleSmallHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleSmallHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleSmallHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleSmallHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleSmallHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Small House 3
	public static class JungleSmallHouse3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleSmallHouse3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleSmallHouse3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleSmallHouse3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleSmallHouse3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Small House 4
	public static class JungleSmallHouse4_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleSmallHouse4_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleSmallHouse4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleSmallHouse4.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleSmallHouse4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Small House 5
	public static class JungleSmallHouse5_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleSmallHouse5_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleSmallHouse5.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleSmallHouse5.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleSmallHouse5.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Small House 6
	public static class JungleSmallHouse6_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleSmallHouse6_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleSmallHouse6.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleSmallHouse6.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleSmallHouse6.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Small House 7
	public static class JungleSmallHouse7_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleSmallHouse7_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleSmallHouse7.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleSmallHouse7.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleSmallHouse7.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Small House 8
	public static class JungleSmallHouse8_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleSmallHouse8_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleSmallHouse8.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleSmallHouse8.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleSmallHouse8.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Stable
	public static class JungleStable_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleStable_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleStable.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleStable.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleStable.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Stepped Farm
	public static class JungleSteppedFarm_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleSteppedFarm_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleSteppedFarm.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleSteppedFarm.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleSteppedFarm.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Stone Animal Pen
	public static class JungleStoneAnimalPen_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleStoneAnimalPen_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleStoneAnimalPen.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleStoneAnimalPen.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleStoneAnimalPen.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Tamed Farm
	public static class JungleTamedFarm_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleTamedFarm_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleTamedFarm.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleTamedFarm.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleTamedFarm.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Tannery 1
	public static class JungleTannery1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleTannery1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleTannery1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleTannery1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleTannery1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Tannery 2
	public static class JungleTannery2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleTannery2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleTannery2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleTannery2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleTannery2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Temple
	public static class JungleTemple_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleTemple_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleTemple.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleTemple.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleTemple.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Tool Smithy 1
	public static class JungleToolSmithy1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleToolSmithy1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleToolSmithy1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleToolSmithy1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleToolSmithy1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Tool Smithy 2
	public static class JungleToolSmithy2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleToolSmithy2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleToolSmithy2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleToolSmithy2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleToolSmithy2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Weapon Smithy
	public static class JungleWeaponSmithy_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleWeaponSmithy_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleWeaponSmithy.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleWeaponSmithy.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleWeaponSmithy.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Wild Farm
	public static class JungleWildFarm_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleWildFarm_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleWildFarm.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleWildFarm.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleWildFarm.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Wood Animal Pen
	public static class JungleWoodAnimalPen_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleWoodAnimalPen_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleWoodAnimalPen.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleWoodAnimalPen.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleWoodAnimalPen.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Road Decor
	public static class JungleStreetDecor_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleStreetDecor_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleStreetDecor.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleStreetDecor.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleStreetDecor.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Road Accent 1
	public static class JungleRoadAccent1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleRoadAccent1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(JungleRoadAccent1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return JungleRoadAccent1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return JungleRoadAccent1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
//	// Jungle Road Accent 2
//	public static class JungleRoadAccent2_Handler implements IVillageCreationHandler
//	{
//		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernJungleRoadAccent2_vals;
//		
//	    @Override
//	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
//	    {
//	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
//	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
//	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
//	    	return new PieceWeight(JungleRoadAccent2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
//	    }
//	    
//	    @Override
//	    public Class<?> getComponentClass() {return JungleRoadAccent2.class;}
//	    
//	    @Override
//	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
//	    {
//	    	if (startPiece instanceof StartVN) {return JungleRoadAccent2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
//	    }
//	}
	
	// Swamp Animal Pen 1
	public static class SwampAnimalPen1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampAnimalPen1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampAnimalPen1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampAnimalPen1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampAnimalPen1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Animal Pen 2
	public static class SwampAnimalPen2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampAnimalPen2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampAnimalPen2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampAnimalPen2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampAnimalPen2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Armorer House
	public static class SwampArmorerHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampArmorerHouse_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampArmorerHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampArmorerHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampArmorerHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Butcher Shop
	public static class SwampButcherShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampButcherShop_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampButcherShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampButcherShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampButcherShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Cartographer
	public static class SwampCartographerHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampCartographerHouse_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampCartographerHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampCartographerHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampCartographerHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Fisher Cottage 1
	public static class SwampFisherCottage1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampFisherCottage1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampFisherCottage1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampFisherCottage1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampFisherCottage1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Fisher Cottage 2
	public static class SwampFisherCottage2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampFisherCottage2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampFisherCottage2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampFisherCottage2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampFisherCottage2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Fletcher House
	public static class SwampFletcherHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampFletcherHouse_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampFletcherHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampFletcherHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampFletcherHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Hut Farm
	public static class SwampHutFarm_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampHutFarm_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampHutFarm.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampHutFarm.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampHutFarm.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Horrible Secret
	public static class SwampHorribleSecret_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampHorribleSecret_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampHorribleSecret.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampHorribleSecret.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampHorribleSecret.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Large House
	public static class SwampLargeHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampLargeHouse_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampLargeHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampLargeHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampLargeHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Library
	public static class SwampLibrary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampLibrary_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampLibrary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampLibrary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampLibrary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Mansion
	public static class SwampMansion_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampMansion_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampMansion.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampMansion.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampMansion.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Mason House
	public static class SwampMasonHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampMasonHouse_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampMasonHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampMasonHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampMasonHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Medium House 1
	public static class SwampMediumHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampMediumHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampMediumHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampMediumHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampMediumHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Medium House 2
	public static class SwampMediumHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampMediumHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampMediumHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampMediumHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampMediumHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Shepherd House 1
	public static class SwampShepherdHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampShepherdHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampShepherdHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampShepherdHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampShepherdHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Shepherd House 2
	public static class SwampShepherdHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampShepherdHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampShepherdHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampShepherdHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampShepherdHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Small House 1
	public static class SwampSmallHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampSmallHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampSmallHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampSmallHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampSmallHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Small House 2
	public static class SwampSmallHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampSmallHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampSmallHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampSmallHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampSmallHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Small House 3
	public static class SwampSmallHouse3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampSmallHouse3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampSmallHouse3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampSmallHouse3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampSmallHouse3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Small House 4
	public static class SwampSmallHouse4_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampSmallHouse4_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampSmallHouse4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampSmallHouse4.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampSmallHouse4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Small House 5
	public static class SwampSmallHouse5_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampSmallHouse5_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampSmallHouse5.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampSmallHouse5.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampSmallHouse5.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Stable
	public static class SwampStable_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampStable_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampStable.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampStable.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampStable.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Tannery
	public static class SwampTannery_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampTannery_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampTannery.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampTannery.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampTannery.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Temple
	public static class SwampTemple_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampTemple_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampTemple.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampTemple.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampTemple.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Tool Smithy
	public static class SwampToolSmithy_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampToolSmithy_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampToolSmithy.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampToolSmithy.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampToolSmithy.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Weapon Smithy
	public static class SwampWeaponSmithy_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampWeaponSmithy_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampWeaponSmithy.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampWeaponSmithy.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampWeaponSmithy.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Wild Farm
	public static class SwampWildFarm_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampWildFarm_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampWildFarm.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampWildFarm.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampWildFarm.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Road Decor
	public static class SwampStreetDecor_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampStreetDecor_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(SwampStreetDecor.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SwampStreetDecor.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SwampStreetDecor.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
//	// Swamp Road Accent
//	public static class SwampRoadAccent_Handler implements IVillageCreationHandler
//	{
//		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernSwampRoadAccent_vals;
//		
//	    @Override
//	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
//	    {
//	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
//	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
//	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
//	    	return new PieceWeight(SwampRoadAccent.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
//	    }
//	    
//	    @Override
//	    public Class<?> getComponentClass() {return SwampRoadAccent.class;}
//	    
//	    @Override
//	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
//	    {
//	    	if (startPiece instanceof StartVN) {return SwampRoadAccent.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
//	    }
//	}
	
	// Grove Animal Pen 1
	public static class GroveAnimalPen1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveAnimalPen1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveAnimalPen1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveAnimalPen1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveAnimalPen1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove armorer
	public static class GroveArmorerHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveArmorerHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveArmorerHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveArmorerHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveArmorerHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
//	// Grove large house
//	public static class GroveBigHouse1_Handler implements IVillageCreationHandler
//	{
//		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveBigHouse1_vals;
//		
//	    @Override
//	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
//	    {
//	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
//	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
//	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
//	    	return new PieceWeight(GroveBigHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
//	    }
//	    
//	    @Override
//	    public Class<?> getComponentClass() {return GroveBigHouse1.class;}
//	    
//	    @Override
//	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
//	    {
//	    	if (startPiece instanceof StartVN) {return GroveBigHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
//	    }
//	}

	// Grove Butcher 1
	public static class GroveButcherShop1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveButcherShop1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveButcherShop1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveButcherShop1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveButcherShop1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Butcher 2
	public static class GroveButcherShop2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveButcherShop2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveButcherShop2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveButcherShop2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveButcherShop2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Cartographer 1
	public static class GroveCartographer1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveCartographer1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveCartographer1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveCartographer1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveCartographer1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Fisher Cottage 1
	public static class GroveFisherCottage1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveFisherCottage1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveFisherCottage1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveFisherCottage1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveFisherCottage1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Fletcher House 1
	public static class GroveFletcherHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveFletcherHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveFletcherHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveFletcherHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveFletcherHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Library 1
	public static class GroveLibrary1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveLibrary1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveLibrary1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveLibrary1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveLibrary1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Library 2
	public static class GroveLibrary2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveLibrary2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveLibrary2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveLibrary2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveLibrary2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Mansion
	public static class GroveMansion_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveMansion_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveMansion.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveMansion.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveMansion.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Mason House 1
	public static class GroveMasonsHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveMasonsHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveMasonsHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveMasonsHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveMasonsHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Medium House 1
	public static class GroveMediumHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveMediumHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveMediumHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveMediumHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveMediumHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Medium House 2
	public static class GroveMediumHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveMediumHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveMediumHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveMediumHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveMediumHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
//	
//	// Plains Market 1
//	public static class PlainsMeetingPoint4_Handler implements IVillageCreationHandler
//	{
//		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsMeetingPoint4_vals;
//		
//	    @Override
//	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
//	    {
//	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
//	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
//	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
//	    	return new PieceWeight(PlainsMeetingPoint4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
//	    }
//	    
//	    @Override
//	    public Class<?> getComponentClass() {return PlainsMeetingPoint4.class;}
//	    
//	    @Override
//	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
//	    {
//	    	if (startPiece instanceof StartVN) {return PlainsMeetingPoint4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
//	    }
//	}
//	
//	// Plains Market 2
//	public static class PlainsMeetingPoint5_Handler implements IVillageCreationHandler
//	{
//		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsMeetingPoint5_vals;
//		
//	    @Override
//	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
//	    {
//	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
//	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
//	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
//	    	return new PieceWeight(PlainsMeetingPoint5.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
//	    }
//	    
//	    @Override
//	    public Class<?> getComponentClass() {return PlainsMeetingPoint5.class;}
//	    
//	    @Override
//	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
//	    {
//	    	if (startPiece instanceof StartVN) {return PlainsMeetingPoint5.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
//	    }
//	}
	
	// Grove Shepherd House
	public static class GroveShepherdsHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveShepherdsHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveShepherdsHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveShepherdsHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveShepherdsHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
//	
//	// Plains Small Farm
//	public static class PlainsSmallFarm1_Handler implements IVillageCreationHandler
//	{
//		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernPlainsSmallFarm1_vals;
//		
//	    @Override
//	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
//	    {
//	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
//	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
//	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
//	    	return new PieceWeight(PlainsSmallFarm1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
//	    }
//	    
//	    @Override
//	    public Class<?> getComponentClass() {return PlainsSmallFarm1.class;}
//	    
//	    @Override
//	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
//	    {
//	    	if (startPiece instanceof StartVN) {return PlainsSmallFarm1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
//	    }
//	}
	
	// Grove Small House 1
	public static class GroveSmallHouse1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveSmallHouse1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveSmallHouse1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveSmallHouse1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveSmallHouse1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Small House 2
	public static class GroveSmallHouse2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveSmallHouse2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveSmallHouse2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveSmallHouse2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveSmallHouse2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Small House 3
	public static class GroveSmallHouse3_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveSmallHouse3_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveSmallHouse3.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveSmallHouse3.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveSmallHouse3.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Small House 4
	public static class GroveSmallHouse4_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveSmallHouse4_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveSmallHouse4.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveSmallHouse4.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveSmallHouse4.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Small House 5
	public static class GroveSmallHouse5_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveSmallHouse5_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveSmallHouse5.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveSmallHouse5.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveSmallHouse5.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Small House 6
	public static class GroveSmallHouse6_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveSmallHouse6_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveSmallHouse6.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveSmallHouse6.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveSmallHouse6.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Small House 7
	public static class GroveSmallHouse7_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveSmallHouse7_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveSmallHouse7.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveSmallHouse7.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveSmallHouse7.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Small House 8
	public static class GroveSmallHouse8_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveSmallHouse8_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveSmallHouse8.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveSmallHouse8.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveSmallHouse8.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Stable 1
	public static class GroveStable1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveStable1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveStable1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveStable1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveStable1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Stable 2
	public static class GroveStable2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveStable2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	// This component spawns animals, so it might be switched off
	    	double weightDouble = ali.get(0); int weightStochastic = (VillageGeneratorConfigHandler.villageAnimalRestrictionLevel<3) ? MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0) : 0;
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveStable2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveStable2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveStable2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Tannery
	public static class GroveTannery1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveTannery1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveTannery1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveTannery1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveTannery1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Shrine
	public static class GroveTemple1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveTemple1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveTemple1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveTemple1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveTemple1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Temple
	public static class GroveTemple2_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveTemple2_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveTemple2.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveTemple2.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveTemple2.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Tool Smithy
	public static class GroveToolSmith1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveToolSmith1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveToolSmith1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveToolSmith1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveToolSmith1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Weapon Smithy
	public static class GroveWeaponsmith1_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveWeaponsmith1_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(GroveWeaponsmith1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return GroveWeaponsmith1.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return GroveWeaponsmith1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
//	
//	// Grove Road Decor
//	public static class GroveStreetDecor1_Handler implements IVillageCreationHandler
//	{
//		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveStreetDecor1_vals;
//		
//	    @Override
//	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
//	    {
//	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
//	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
//	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
//	    	return new PieceWeight(GroveStreetDecor1.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
//	    }
//	    
//	    @Override
//	    public Class<?> getComponentClass() {return GroveStreetDecor1.class;}
//	    
//	    @Override
//	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
//	    {
//	    	if (startPiece instanceof StartVN) {return GroveStreetDecor1.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
//	    }
//	}
	
//	// Grove Road Accent
//	public static class GroveRoadAccent_Handler implements IVillageCreationHandler
//	{
//		ArrayList<Double> ali = VillageGeneratorConfigHandler.componentModernGroveRoadAccent_vals;
//		
//	    @Override
//	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
//	    {
//	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
//	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
//	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
//	    	return new PieceWeight(GroveRoadAccent.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
//	    }
//	    
//	    @Override
//	    public Class<?> getComponentClass() {return GroveRoadAccent.class;}
//	    
//	    @Override
//	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
//	    {
//	    	if (startPiece instanceof StartVN) {return GroveRoadAccent.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
//	    
//	}
	
	
	/*
	 * Mod structures
	 */
		
	// Sign Post
	public static class SignPost_Handler implements IVillageCreationHandler
	{	
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	return new PieceWeight(SignPost.class, (GeneralConfig.antiqueAtlasPlaceSignPosts && Block.getBlockFromName(ModObjects.signPost_SP)!=null) ? Integer.MAX_VALUE/3 : 0, 1);
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return SignPost.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return SignPost.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	
	// === DragonQuest Respect Mod === //
	
	// Plains Armory
	public static class DragonQuestRespectModPlainsArmory_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModPlainsArmoryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.PlainsArmory.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.PlainsArmory.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.PlainsArmory.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Armory
	public static class DragonQuestRespectModDesertArmory_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModDesertArmoryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.DesertArmory.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.DesertArmory.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.DesertArmory.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Armory
	public static class DragonQuestRespectModTaigaArmory_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModTaigaArmoryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.TaigaArmory.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.TaigaArmory.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.TaigaArmory.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Armory
	public static class DragonQuestRespectModSavannaArmory_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModSavannaArmoryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.SavannaArmory.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.SavannaArmory.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.SavannaArmory.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Armory
	public static class DragonQuestRespectModSnowyArmory_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModSnowyArmoryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.SnowyArmory.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.SnowyArmory.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.SnowyArmory.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Armory
	public static class DragonQuestRespectModJungleArmory_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModJungleArmoryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.JungleArmory.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.JungleArmory.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.JungleArmory.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Armory
	public static class DragonQuestRespectModSwampArmory_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModSwampArmoryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.SwampArmory.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.SwampArmory.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.SwampArmory.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
    
    // Grove Armory
    public static class DragonQuestRespectModGroveArmory_Handler implements IVillageCreationHandler
    {
        ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModGroveArmoryStats_vals;
        
        @Override
        public PieceWeight getVillagePieceWeight(Random random, int villageSize)
        {
            double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
            double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
            double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
            return new PieceWeight(DragonQuestRespectMod.GroveArmory.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
        }
        
        @Override
        public Class<?> getComponentClass() {return DragonQuestRespectMod.GroveArmory.class;}
        
        @Override
        public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
        {
            if (startPiece instanceof StartVN) {return DragonQuestRespectMod.GroveArmory.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
        }
    }
	
	// Plains Bank
	public static class DragonQuestRespectModPlainsBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModPlainsBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.DesertBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.DesertBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.DesertBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Bank
	public static class DragonQuestRespectModDesertBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModDesertBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.DesertBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.DesertBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.DesertBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Bank
	public static class DragonQuestRespectModTaigaBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModTaigaBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.TaigaBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.TaigaBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.TaigaBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Bank
	public static class DragonQuestRespectModSavannaBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModSavannaBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.SavannaBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.SavannaBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.SavannaBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Bank
	public static class DragonQuestRespectModSnowyBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModSnowyBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.SnowyBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.SnowyBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.SnowyBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Bank
	public static class DragonQuestRespectModJungleBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModJungleBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.JungleBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.JungleBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.JungleBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Bank
	public static class DragonQuestRespectModSwampBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModSwampBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.SwampBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.SwampBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.SwampBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Bank
	public static class DragonQuestRespectModGroveBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModGroveBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.GroveBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.GroveBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.GroveBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Inn
	public static class DragonQuestRespectModPlainsInn_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModPlainsInnStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.PlainsInn.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.PlainsInn.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.PlainsInn.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Inn
	public static class DragonQuestRespectModDesertInn_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModDesertInnStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.DesertInn.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.DesertInn.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.DesertInn.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Inn
	public static class DragonQuestRespectModTaigaInn_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModTaigaInnStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.TaigaInn.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.TaigaInn.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.TaigaInn.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Inn
	public static class DragonQuestRespectModSavannaInn_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModSavannaInnStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.SavannaInn.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.SavannaInn.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.SavannaInn.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Inn
	public static class DragonQuestRespectModSnowyInn_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModSnowyInnStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.SnowyInn.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.SnowyInn.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.SnowyInn.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Inn
	public static class DragonQuestRespectModJungleInn_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModJungleInnStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.JungleInn.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.JungleInn.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.JungleInn.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Inn
	public static class DragonQuestRespectModSwampInn_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModSwampInnStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.SwampInn.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.SwampInn.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.SwampInn.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Pawn Shop
	public static class DragonQuestRespectModPlainsPawnShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModPlainsPawnShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.PlainsPawnShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.PlainsPawnShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.PlainsPawnShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Pawn Shop
	public static class DragonQuestRespectModDesertPawnShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModDesertPawnShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.DesertPawnShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.DesertPawnShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.DesertPawnShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Pawn Shop
	public static class DragonQuestRespectModTaigaPawnShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModTaigaPawnShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.TaigaPawnShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.TaigaPawnShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.TaigaPawnShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Pawn Shop
	public static class DragonQuestRespectModSavannaPawnShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModSavannaPawnShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.SavannaPawnShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.SavannaPawnShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.SavannaPawnShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Pawn Shop
	public static class DragonQuestRespectModSnowyPawnShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModSnowyPawnShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.SnowyPawnShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.SnowyPawnShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.SnowyPawnShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Pawn Shop
	public static class DragonQuestRespectModJunglePawnShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModJunglePawnShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.JunglePawnShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.JunglePawnShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.JunglePawnShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Pawn Shop
	public static class DragonQuestRespectModSwampPawnShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModSwampPawnShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.SwampPawnShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.SwampPawnShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.SwampPawnShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Pawn Shop
	public static class DragonQuestRespectModGrovePawnShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.dragonQuestRespectModGrovePawnShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(DragonQuestRespectMod.GrovePawnShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return DragonQuestRespectMod.GrovePawnShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return DragonQuestRespectMod.GrovePawnShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	
	// === Growthcraft === //
	
	// Plains Apiary
	public static class GrowthcraftPlainsApiary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftPlainsApiaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.PlainsApiary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.PlainsApiary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.PlainsApiary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Apiary
	public static class GrowthcraftDesertApiary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftDesertApiaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.DesertApiary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.DesertApiary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.DesertApiary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Apiary
	public static class GrowthcraftTaigaApiary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftTaigaApiaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.TaigaApiary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.TaigaApiary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.TaigaApiary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Apiary
	public static class GrowthcraftSavannaApiary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSavannaApiaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SavannaApiary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SavannaApiary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SavannaApiary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Apiary
	public static class GrowthcraftSnowyApiary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSnowyApiaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SnowyApiary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SnowyApiary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SnowyApiary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Apiary
	public static class GrowthcraftJungleApiary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftJungleApiaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.JungleApiary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.JungleApiary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.JungleApiary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Apiary
	public static class GrowthcraftSwampApiary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSwampApiaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SwampApiary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SwampApiary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SwampApiary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Apiary
	public static class GrowthcraftGroveApiary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftGroveApiaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.GroveApiary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.GroveApiary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.GroveApiary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Grape Vineyard
	public static class GrowthcraftPlainsGrapeVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftPlainsGrapeVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.PlainsGrapeVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.PlainsGrapeVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.PlainsGrapeVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Grape Vineyard
	public static class GrowthcraftDesertGrapeVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftDesertGrapeVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.DesertGrapeVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.DesertGrapeVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.DesertGrapeVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Grape Vineyard
	public static class GrowthcraftTaigaGrapeVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftTaigaGrapeVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.TaigaGrapeVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.TaigaGrapeVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.TaigaGrapeVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Grape Vineyard
	public static class GrowthcraftSavannaGrapeVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSavannaGrapeVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SavannaGrapeVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SavannaGrapeVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SavannaGrapeVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Grape Vineyard
	public static class GrowthcraftSnowyGrapeVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSnowyGrapeVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SnowyGrapeVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SnowyGrapeVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SnowyGrapeVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Grape Vineyard
	public static class GrowthcraftJungleGrapeVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftJungleGrapeVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.JungleGrapeVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.JungleGrapeVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.JungleGrapeVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Grape Vineyard
	public static class GrowthcraftSwampGrapeVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSwampGrapeVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SwampGrapeVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SwampGrapeVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SwampGrapeVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Hop Vineyard
	public static class GrowthcraftPlainsHopVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftPlainsHopVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.PlainsHopVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.PlainsHopVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.PlainsHopVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Hop Vineyard
	public static class GrowthcraftDesertHopVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftDesertHopVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.DesertHopVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.DesertHopVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.DesertHopVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Hop Vineyard
	public static class GrowthcraftTaigaHopVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftTaigaHopVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.TaigaHopVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.TaigaHopVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.TaigaHopVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Hop Vineyard
	public static class GrowthcraftSavannaHopVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSavannaHopVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SavannaHopVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SavannaHopVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SavannaHopVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Hop Vineyard
	public static class GrowthcraftSnowyHopVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSnowyHopVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SnowyHopVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SnowyHopVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SnowyHopVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Hop Vineyard
	public static class GrowthcraftJungleHopVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftJungleHopVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.JungleHopVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.JungleHopVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.JungleHopVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Hop Vineyard
	public static class GrowthcraftSwampHopVineyard_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSwampHopVineyardStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SwampHopVineyard.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SwampHopVineyard.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SwampHopVineyard.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Rice Field
	public static class GrowthcraftPlainsRiceField_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftPlainsRiceFieldStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.PlainsRiceField.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.PlainsRiceField.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.PlainsRiceField.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Rice Field
	public static class GrowthcraftDesertRiceField_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftDesertRiceFieldStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.DesertRiceField.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.DesertRiceField.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.DesertRiceField.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Rice Field
	public static class GrowthcraftTaigaRiceField_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftTaigaRiceFieldStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.TaigaRiceField.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.TaigaRiceField.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.TaigaRiceField.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Rice Field
	public static class GrowthcraftSavannaRiceField_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSavannaRiceFieldStats_vals;
		 
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SavannaRiceField.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SavannaRiceField.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SavannaRiceField.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Rice Field
	public static class GrowthcraftSnowyRiceField_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSnowyRiceFieldStats_vals;
		 
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SnowyRiceField.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SnowyRiceField.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SnowyRiceField.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Rice Field
	public static class GrowthcraftJungleRiceField_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftJungleRiceFieldStats_vals;
		 
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.JungleRiceField.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.JungleRiceField.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.JungleRiceField.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Rice Field
	public static class GrowthcraftSwampRiceField_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSwampRiceFieldStats_vals;
		 
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SwampRiceField.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SwampRiceField.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SwampRiceField.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Rice Field
	public static class GrowthcraftGroveRiceField_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftGroveRiceFieldStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.GroveRiceField.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.GroveRiceField.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.GroveRiceField.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Tavern
	public static class GrowthcraftPlainsTavern_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftPlainsTavernStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.PlainsTavern.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.PlainsTavern.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.PlainsTavern.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Tavern
	public static class GrowthcraftDesertTavern_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftDesertTavernStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.DesertTavern.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.DesertTavern.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.DesertTavern.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Tavern
	public static class GrowthcraftTaigaTavern_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftTaigaTavernStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.TaigaTavern.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.TaigaTavern.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.TaigaTavern.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Tavern
	public static class GrowthcraftSavannaTavern_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSavannaTavernStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SavannaTavern.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SavannaTavern.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SavannaTavern.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Tavern
	public static class GrowthcraftSnowyTavern_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSnowyTavernStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SnowyTavern.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SnowyTavern.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SnowyTavern.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Tavern
	public static class GrowthcraftJungleTavern_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftJungleTavernStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.JungleTavern.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.JungleTavern.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.JungleTavern.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Tavern
	public static class GrowthcraftSwampTavern_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftSwampTavernStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.SwampTavern.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.SwampTavern.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.SwampTavern.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Tavern
	public static class GrowthcraftGroveTavern_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.growthcraftGroveTavernStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Growthcraft.GroveTavern.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Growthcraft.GroveTavern.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Growthcraft.GroveTavern.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	
	// === Immersive Engineering === //
	
	// Plains Engineer's House
	public static class ImmersiveEngineeringPlainsEngineersHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.immersiveEngineeringPlainsEngineersHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(ImmersiveEngineering.PlainsEngineersHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return ImmersiveEngineering.PlainsEngineersHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return ImmersiveEngineering.PlainsEngineersHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Engineer's House
	public static class ImmersiveEngineeringDesertEngineersHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.immersiveEngineeringDesertEngineersHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(ImmersiveEngineering.DesertEngineersHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return ImmersiveEngineering.DesertEngineersHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return ImmersiveEngineering.DesertEngineersHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Engineer's House
	public static class ImmersiveEngineeringTaigaEngineersHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.immersiveEngineeringTaigaEngineersHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(ImmersiveEngineering.TaigaEngineersHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return ImmersiveEngineering.TaigaEngineersHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return ImmersiveEngineering.TaigaEngineersHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Engineer's House
	public static class ImmersiveEngineeringSavannaEngineersHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.immersiveEngineeringSavannaEngineersHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(ImmersiveEngineering.SavannaEngineersHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return ImmersiveEngineering.SavannaEngineersHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return ImmersiveEngineering.SavannaEngineersHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Engineer's House
	public static class ImmersiveEngineeringSnowyEngineersHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.immersiveEngineeringSnowyEngineersHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(ImmersiveEngineering.SnowyEngineersHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return ImmersiveEngineering.SnowyEngineersHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return ImmersiveEngineering.SnowyEngineersHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Engineer's House
	public static class ImmersiveEngineeringJungleEngineersHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.immersiveEngineeringJungleEngineersHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(ImmersiveEngineering.JungleEngineersHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return ImmersiveEngineering.JungleEngineersHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return ImmersiveEngineering.JungleEngineersHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Engineer's House
	public static class ImmersiveEngineeringSwampEngineersHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.immersiveEngineeringSwampEngineersHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(ImmersiveEngineering.SwampEngineersHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return ImmersiveEngineering.SwampEngineersHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return ImmersiveEngineering.SwampEngineersHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Engineer's House
	public static class ImmersiveEngineeringGroveEngineersHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.immersiveEngineeringGroveEngineersHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(ImmersiveEngineering.GroveEngineersHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return ImmersiveEngineering.GroveEngineersHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return ImmersiveEngineering.GroveEngineersHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	
	// === Rats  === //
	
	// Plains Plague Doctor House
	public static class RatsPlainsPlagueDoctorHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.ratsPlainsPlagueDoctorHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Rats.PlainsPlagueDoctorHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Rats.PlainsPlagueDoctorHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Rats.PlainsPlagueDoctorHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Plague Doctor House
	public static class RatsDesertPlagueDoctorHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.ratsDesertPlagueDoctorHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Rats.DesertPlagueDoctorHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Rats.DesertPlagueDoctorHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Rats.DesertPlagueDoctorHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Plague Doctor House
	public static class RatsTaigaPlagueDoctorHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.ratsTaigaPlagueDoctorHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Rats.TaigaPlagueDoctorHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Rats.TaigaPlagueDoctorHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Rats.TaigaPlagueDoctorHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Plague Doctor House
	public static class RatsSavannaPlagueDoctorHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.ratsSavannaPlagueDoctorHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Rats.SavannaPlagueDoctorHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Rats.SavannaPlagueDoctorHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Rats.SavannaPlagueDoctorHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Plague Doctor House
	public static class RatsSnowyPlagueDoctorHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.ratsSnowyPlagueDoctorHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Rats.SnowyPlagueDoctorHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Rats.SnowyPlagueDoctorHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Rats.SnowyPlagueDoctorHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Plague Doctor House
	public static class RatsJunglePlagueDoctorHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.ratsJunglePlagueDoctorHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Rats.JunglePlagueDoctorHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Rats.JunglePlagueDoctorHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Rats.JunglePlagueDoctorHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Plague Doctor House
	public static class RatsSwampPlagueDoctorHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.ratsSwampPlagueDoctorHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Rats.SwampPlagueDoctorHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Rats.SwampPlagueDoctorHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Rats.SwampPlagueDoctorHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Plague Doctor House
	public static class RatsGrovePlagueDoctorHouse_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.ratsGrovePlagueDoctorHouseStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Rats.GrovePlagueDoctorHouse.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Rats.GrovePlagueDoctorHouse.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Rats.GrovePlagueDoctorHouse.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	
	// === Thaumcraft === //
	
	// Plains Wizard Tower
	public static class ThaumcraftPlainsWizardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftPlainsWizardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.PlainsWizardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.PlainsWizardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.PlainsWizardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Wizard Tower
	public static class ThaumcraftDesertWizardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftDesertWizardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.DesertWizardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.DesertWizardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.DesertWizardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Wizard Tower
	public static class ThaumcraftTaigaWizardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftTaigaWizardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.TaigaWizardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.TaigaWizardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.TaigaWizardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Wizard Tower
	public static class ThaumcraftSavannaWizardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftSavannaWizardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.SavannaWizardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.SavannaWizardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.SavannaWizardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Wizard Tower
	public static class ThaumcraftSnowyWizardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftSnowyWizardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.SnowyWizardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.SnowyWizardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.SnowyWizardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Wizard Tower
	public static class ThaumcraftJungleWizardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftJungleWizardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.JungleWizardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.JungleWizardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.JungleWizardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Wizard Tower
	public static class ThaumcraftSwampWizardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftSwampWizardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.SwampWizardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.SwampWizardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.SwampWizardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Wizard Tower
	public static class ThaumcraftGroveWizardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftGroveWizardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.GroveWizardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.GroveWizardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.GroveWizardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Bank
	public static class ThaumcraftPlainsBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftPlainsBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.PlainsBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.PlainsBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.PlainsBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Bank
	public static class ThaumcraftDesertBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftDesertBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.DesertBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.DesertBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.DesertBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Bank
	public static class ThaumcraftTaigaBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftTaigaBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.TaigaBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.TaigaBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.TaigaBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Bank
	public static class ThaumcraftSavannaBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftSavannaBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.SavannaBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.SavannaBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.SavannaBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Bank
	public static class ThaumcraftSnowyBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftSnowyBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.SnowyBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.SnowyBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.SnowyBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Bank
	public static class ThaumcraftJungleBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftJungleBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.JungleBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.JungleBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.JungleBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Bank
	public static class ThaumcraftSwampBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftSwampBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.SwampBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.SwampBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.SwampBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Bank
	public static class ThaumcraftGroveBank_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.thaumcraftGroveBankStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Thaumcraft.GroveBank.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Thaumcraft.GroveBank.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Thaumcraft.GroveBank.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	
	// === Witchery === //
	
	// Plains Witch Hut
	public static class witcheryPlainsWitchHut_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryPlainsWitchHutStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.PlainsWitchHut.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.PlainsWitchHut.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.PlainsWitchHut.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Witch Hut
	public static class witcheryDesertWitchHut_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryDesertWitchHutStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.DesertWitchHut.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.DesertWitchHut.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.DesertWitchHut.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Witch Hut
	public static class witcheryTaigaWitchHut_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryTaigaWitchHutStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.TaigaWitchHut.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.TaigaWitchHut.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.TaigaWitchHut.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Witch Hut
	public static class witcherySavannaWitchHut_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySavannaWitchHutStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SavannaWitchHut.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SavannaWitchHut.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SavannaWitchHut.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Witch Hut
	public static class witcherySnowyWitchHut_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySnowyWitchHutStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SnowyWitchHut.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SnowyWitchHut.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SnowyWitchHut.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Witch Hut
	public static class witcheryJungleWitchHut_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryJungleWitchHutStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.JungleWitchHut.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.JungleWitchHut.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.JungleWitchHut.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Witch Hut
	public static class witcherySwampWitchHut_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySwampWitchHutStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SwampWitchHut.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SwampWitchHut.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SwampWitchHut.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Witch Hut
	public static class witcheryGroveWitchHut_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryGroveWitchHutStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.GroveWitchHut.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.GroveWitchHut.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.GroveWitchHut.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Apothecary
	public static class witcheryPlainsApothecary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryPlainsApothecaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.PlainsApothecary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.PlainsApothecary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.PlainsApothecary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Apothecary
	public static class witcheryDesertApothecary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryDesertApothecaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.DesertApothecary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.DesertApothecary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.DesertApothecary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Apothecary
	public static class witcheryTaigaApothecary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryTaigaApothecaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.TaigaApothecary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.TaigaApothecary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.TaigaApothecary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Apothecary
	public static class witcherySavannaApothecary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySavannaApothecaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SavannaApothecary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SavannaApothecary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SavannaApothecary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Apothecary
	public static class witcherySnowyApothecary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySnowyApothecaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SnowyApothecary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SnowyApothecary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SnowyApothecary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Apothecary
	public static class witcheryJungleApothecary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryJungleApothecaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.JungleApothecary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.JungleApothecary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.JungleApothecary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Apothecary
	public static class witcherySwampApothecary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySwampApothecaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SwampApothecary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SwampApothecary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SwampApothecary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Apothecary
	public static class witcheryGroveApothecary_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryGroveApothecaryStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.GroveApothecary.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.GroveApothecary.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.GroveApothecary.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Book Shop
	public static class witcheryPlainsBookShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryPlainsBookShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.PlainsBookShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.PlainsBookShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.PlainsBookShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Book Shop
	public static class witcheryDesertBookShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryDesertBookShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.DesertBookShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.DesertBookShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.DesertBookShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Book Shop
	public static class witcheryTaigaBookShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryTaigaBookShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.TaigaBookShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.TaigaBookShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.TaigaBookShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Book Shop
	public static class witcherySavannaBookShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySavannaBookShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SavannaBookShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SavannaBookShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SavannaBookShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Book Shop
	public static class witcherySnowyBookShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySnowyBookShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SnowyBookShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SnowyBookShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SnowyBookShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Book Shop
	public static class witcheryJungleBookShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryJungleBookShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.JungleBookShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.JungleBookShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.JungleBookShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Book Shop
	public static class witcherySwampBookShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySwampBookShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SwampBookShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SwampBookShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SwampBookShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Grove Book Shop
	public static class witcheryGroveBookShop_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryGroveBookShopStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.GroveBookShop.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.GroveBookShop.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SwampBookShop.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Plains Guard Tower
	public static class witcheryPlainsGuardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryPlainsGuardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.PlainsGuardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.PlainsGuardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.PlainsGuardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Guard Tower
	public static class witcheryDesertGuardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryDesertGuardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.DesertGuardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.DesertGuardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.DesertGuardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Guard Tower
	public static class witcheryTaigaGuardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryTaigaGuardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.TaigaGuardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.TaigaGuardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.TaigaGuardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Guard Tower
	public static class witcherySavannaGuardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySavannaGuardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SavannaGuardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SavannaGuardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SavannaGuardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Guard Tower
	public static class witcherySnowyGuardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySnowyGuardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SnowyGuardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SnowyGuardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SnowyGuardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Guard Tower
	public static class witcheryJungleGuardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryJungleGuardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.JungleGuardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.JungleGuardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.JungleGuardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Guard Tower
	public static class witcherySwampGuardTower_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySwampGuardTowerStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SwampGuardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SwampGuardTower.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SwampGuardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
    
    // Grove Guard Tower
    public static class witcheryGroveGuardTower_Handler implements IVillageCreationHandler
    {
        ArrayList<Double> ali = ModComponentConfigHandler.witcheryGroveGuardTowerStats_vals;
        
        @Override
        public PieceWeight getVillagePieceWeight(Random random, int villageSize)
        {
            double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
            double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
            double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
            return new PieceWeight(Witchery.GroveGuardTower.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
        }
        
        @Override
        public Class<?> getComponentClass() {return Witchery.GroveGuardTower.class;}
        
        @Override
        public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
        {
            if (startPiece instanceof StartVN) {return Witchery.GroveGuardTower.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
        }
    }
	
	// Plains Keep
	public static class witcheryPlainsKeep_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryPlainsKeepStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.PlainsKeep.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.PlainsKeep.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.PlainsKeep.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Desert Keep
	public static class witcheryDesertKeep_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryDesertKeepStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.DesertKeep.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.DesertKeep.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.DesertKeep.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Taiga Keep
	public static class witcheryTaigaKeep_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryTaigaKeepStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.TaigaKeep.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.TaigaKeep.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.TaigaKeep.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Savanna Keep
	public static class witcherySavannaKeep_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySavannaKeepStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SavannaKeep.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SavannaKeep.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SavannaKeep.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Snowy Keep
	public static class witcherySnowyKeep_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySnowyKeepStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SnowyKeep.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SnowyKeep.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SnowyKeep.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Jungle Keep
	public static class witcheryJungleKeep_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcheryJungleKeepStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.JungleKeep.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.JungleKeep.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.JungleKeep.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
	
	// Swamp Keep
	public static class witcherySwampKeep_Handler implements IVillageCreationHandler
	{
		ArrayList<Double> ali = ModComponentConfigHandler.witcherySwampKeepStats_vals;
		
	    @Override
	    public PieceWeight getVillagePieceWeight(Random random, int villageSize)
	    {
	    	double weightDouble = ali.get(0); int weightStochastic = MathHelper.floor_double(weightDouble) + (random.nextDouble()<(weightDouble%1) ? 1:0);
	    	double lowerLimitDouble = villageSize * ali.get(1) + ali.get(2); int lowerLimitStochastic = MathHelper.floor_double(lowerLimitDouble) + (random.nextDouble()<(lowerLimitDouble%1) ? 1:0);
	    	double upperLimitDouble = villageSize * ali.get(3) + ali.get(4); int upperLimitStochastic = MathHelper.floor_double(upperLimitDouble) + (random.nextDouble()<(upperLimitDouble%1) ? 1:0);
	    	return new PieceWeight(Witchery.SwampKeep.class, weightStochastic, MathHelper.getRandomIntegerInRange(random, lowerLimitStochastic, upperLimitStochastic));
	    }
	    
	    @Override
	    public Class<?> getComponentClass() {return Witchery.SwampKeep.class;}
	    
	    @Override
	    public Object buildComponent(PieceWeight villagePiece, Start startPiece, @SuppressWarnings("rawtypes") List pieces, Random random, int x, int y, int z, int horizIndex, int componentType)
	    {
	    	if (startPiece instanceof StartVN) {return Witchery.SwampKeep.buildComponent((StartVN)startPiece, pieces, random, x, y, z, horizIndex, componentType);} return null;
	    }
	}
}