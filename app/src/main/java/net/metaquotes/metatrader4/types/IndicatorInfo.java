package net.metaquotes.metatrader4.types;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class IndicatorInfo implements Serializable {
    public int apply;
    public boolean canCalculateFromBase;
    public boolean canCalculateFromPrevious;
    public byte[] data = new byte[ChatMessage.NOT_SENT];
    public final List<GraphInfo> graph = new ArrayList();
    public final List<LevelInfo> levels = new ArrayList();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class GraphInfo implements Serializable {
        public final int[] colors = new int[16];
        public int colorsTotal;
        public String name;
        public int shift;
        public int width;

        public void a(GraphInfo graphInfo) {
            this.name = graphInfo.name;
            this.width = graphInfo.width;
            this.colorsTotal = graphInfo.colorsTotal;
            int[] iArr = graphInfo.colors;
            int[] iArr2 = this.colors;
            System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
            this.shift = graphInfo.shift;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class LevelInfo implements Serializable {
        public int color;
        public double level;
        public String name;
        public int style;
        public int width;

        public LevelInfo(String str, double d, int i, int i2, int i3) {
            this.name = str;
            this.level = d;
            this.color = i;
            this.width = i2;
            this.style = i3;
        }
    }
}
