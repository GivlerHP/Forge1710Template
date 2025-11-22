package com.name.modid;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.Mod.Instance;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

@Mod(modid= ModName.ID, name= ModName.NAME, version= ModName.VERSION)
public class ModName {
	public static final String ID = "modid";
	public static final String NAME = "ModName";
	public static final String VERSION = "@VERSION@";
	
	@Instance(ID)
	public static ModName instance;
	
	@SidedProxy(clientSide="com.name.modid.ClientProxy", serverSide="com.name.modid.CommonProxy")
	public static CommonProxy proxy;


	@EventHandler
	public void preInit(FMLPreInitializationEvent event) {
		proxy.preInit(event);
	}
	
	@EventHandler
	public void init(FMLInitializationEvent event){
		proxy.init(event);
	}
	
	@EventHandler
	public void postInit(FMLPostInitializationEvent event) {
		proxy.postInit(event);
	}
}
