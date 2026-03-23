package net.metaquotes.metatrader4.types;

import net.metaquotes.metatrader4.tools.MQString;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class TradeSymbol {
    public final int a;
    public final String b;
    public final String c;
    public final byte d;
    public final byte e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    protected TradeSymbol(int i, MQString mQString, MQString mQString2, byte b, int i2, int i3, int i4, int i5, byte b2, int i6, int i7) {
        this.a = i;
        this.h = i2;
        this.g = i3;
        this.f = i4;
        this.i = i5;
        this.e = b2;
        this.b = mQString.toString();
        this.c = mQString2.toString();
        this.d = b;
        this.j = i6;
        this.k = i7;
    }

    public String toString() {
        return this.b;
    }
}
