package org.embeddedt.embeddium.impl;

import cpw.mods.fml.common.Loader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.launchwrapper.Launch;
import org.embeddedt.embeddium.compat.mc.IResourceLocation;
import org.embeddedt.embeddium.compat.mc.MCNativeImage;
import org.embeddedt.embeddium.compat.mc.MinecraftVersionShimService;
import org.embeddedt.embeddium.compat.mc.PlatformUtilService;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector4f;

import java.io.IOException;
import java.nio.file.Path;

public class MinecraftArchaicVersionShimImpl implements MinecraftVersionShimService, PlatformUtilService {
    private static final boolean isDevelopmentEnvironment = (boolean) Launch.blackboard.get("fml.deobfuscatedEnvironment");


    @Override
    public boolean isOnOSX() {
        return false;
    }

    @Override
    public int getMipmapLevels() {
        return 0;
    }

    @Override
    public boolean isModLoaded(String modId) {
        return Loader.isModLoaded(modId);
    }

    @Override
    public String translate(String key, Object... args) {
        return I18n.format(key, args);
    }

    @Override
    public boolean isLevelLoaded() {
        return Minecraft.getMinecraft().theWorld != null;
    }

    @Override
    public int getRenderDistanceInBlocks() {
        return 0;
    }

    @Override
    public Vector3d getUnshiftedCameraPosition() {
        return null;
    }

    @Override
    public float getSkyAngle() {
        return 0;
    }

    @Override
    public void applyRotationYP(Matrix4f preCelestial, float degrees) {

    }

    @Override
    public void applyRotationXP(Matrix4f preCelestial, float degrees) {

    }

    @Override
    public void applyRotationZP(Matrix4f preCelestial, float degrees) {

    }

    @Override
    public int getMoonPhase() {
        return 0;
    }

    @Override
    public long getDayTime() {
        return 0;
    }

    @Override
    public long getDimensionTime(long orElse) {
        return 0;
    }

    @Override
    public boolean isCurrentDimensionNether() {
        return false;
    }

    @Override
    public boolean isCurrentDimensionEnd() {
        return false;
    }

    @Override
    public int getMinecraftRenderHeight() {
        return 0;
    }

    @Override
    public int getMinecraftRenderWidth() {
        return 0;
    }

    @Override
    public int getBedrockLevel() {
        return 0;
    }

    @Override
    public float getCloudHeight() {
        return 0;
    }

    @Override
    public int getHeightLimit() {
        return 0;
    }

    @Override
    public int getLogicalHeightLimit() {
        return 0;
    }

    @Override
    public boolean hasCeiling() {
        return false;
    }

    @Override
    public boolean hasSkyLight() {
        return false;
    }

    @Override
    public float getAmbientLight() {
        return 0;
    }

    @Override
    public Vector3d getPlayerLookVector() {
        return null;
    }

    @Override
    public Vector3d getPlayerBodyVector() {
        return null;
    }

    @Override
    public Vector4f getLightningBoltPosition() {
        return null;
    }

    @Override
    public float getThunderStrength() {
        return 0;
    }

    @Override
    public float getCurrentHealth() {
        return 0;
    }

    @Override
    public float getCurrentHunger() {
        return 0;
    }

    @Override
    public float getCurrentAir() {
        return 0;
    }

    @Override
    public float getCurrentArmor() {
        return 0;
    }

    @Override
    public float getMaxAir() {
        return 0;
    }

    @Override
    public float getMaxHealth() {
        return 0;
    }

    @Override
    public boolean isFirstPersonCamera() {
        return false;
    }

    @Override
    public boolean isSpectator() {
        return false;
    }

    @Override
    public Vector3d getEyePosition() {
        return null;
    }

    @Override
    public MCNativeImage createNativeImage(int width, int height, boolean useCalloc) {
        return null;
    }

    @Override
    public MCNativeImage[] createNativeImageArray(int size) {
        return new MCNativeImage[0];
    }

    @Override
    public IResourceLocation makeResourceLocation(String namespace, String path) {
        return null;
    }

    @Override
    public IResourceLocation makeResourceLocation(String str) {
        return null;
    }

    @Override
    public void reloadIris() throws IOException {

    }

    @Override
    public boolean irisAllowConcurrentUpdate() {
        return false;
    }

    @Override
    public boolean isLoadValid() {
        return false;
    }

    @Override
    public boolean modPresent(String modid) {
        return Loader.isModLoaded(modid);
    }

    @Override
    public String getModName(String modId) {
        return "";
    }


    @Override
    public boolean isDevelopmentEnvironment() {
        return isDevelopmentEnvironment;
    }

    @Override
    public Path getConfigDir() {
        return Minecraft.getMinecraft().mcDataDir.toPath().resolve("config");
    }

    @Override
    public Path getGameDir() {
        return Minecraft.getMinecraft().mcDataDir.toPath();
    }
}
