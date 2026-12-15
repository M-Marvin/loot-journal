package dev.obscuria.lootjournal.util;

import java.util.function.Function;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

public class TiledBlit {

    /** Helper replacement for now gone "blit tiled" function */
    public static void blitTiled(GuiGraphics extractor, Function<ResourceLocation, RenderType> renderTypeGetter, ResourceLocation texture,
    		int x, int y, int u, int v, int w, int h, int tileW, int tileH, int textureWidth, int textureHeight) {
    	
        int u2 = u;
        int w2 = w;
        int tileW2 = tileW;
        
        if (w < 0) {
            u2 += tileW;
            w = -w;
            tileW2 = -tileW;
        }
        
        int tw;
        for (tw = w2; Math.abs(tw) >= tileW; tw -= tileW2) {
        	innerBlitTiledVertical(extractor, renderTypeGetter, texture, x + (w - Math.abs(tw)), y, u2, v, tileW, h, tileW2, tileH, textureWidth, textureHeight);
        }
        innerBlitTiledVertical(extractor, renderTypeGetter, texture, x + (w - Math.abs(tw)), y, u2, v, Math.abs(tw), h, tw, tileH, textureWidth, textureHeight);
        
    }

    private static void innerBlitTiledVertical(GuiGraphics extractor, Function<ResourceLocation, RenderType> renderTypeGetter, ResourceLocation texture,
    		int x, int y, int u, int v, int w, int h, int tileW, int tileH, int textureWidth, int textureHeight) {
    	
        int v2 = v;
        int h2 = h;
        int tileH2 = tileH;
        
        if (h < 0) {
            v2 += tileH;
            h = -h;
            tileH2 = -tileH;
        }
        
        int th;
        for (th = h2; Math.abs(th) >= tileH; th -= tileH2) {
        	extractor.blit(RenderType::guiTextured, texture, x, y + (h - Math.abs(th)), u, v2, w, tileH, tileW, tileH2, textureWidth, textureHeight);
        }
        extractor.blit(RenderType::guiTextured, texture, x, y + (h - Math.abs(th)), u, v2, w, Math.abs(th), tileW, th, textureWidth, textureHeight);
        
    }

}
