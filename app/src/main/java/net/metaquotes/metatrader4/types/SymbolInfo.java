package net.metaquotes.metatrader4.types;

import net.metaquotes.metatrader4.tools.MQString;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SymbolInfo {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final byte e;
    public final int f;
    public final boolean g;
    public final int h;
    public final double i;
    public final double j;
    public final int k;
    public final boolean l;
    public final int m;
    public final double n;
    public final double o;
    public final int p;
    public final double q;
    public final double r;
    public final double s;
    public final double t;
    public final String u;
    public final String v;

    private SymbolInfo(MQString mQString, MQString mQString2, boolean z, int i, byte b, int i2, boolean z2, int i3, double d, double d2, int i4, boolean z3, int i5, double d3, double d4, int i6, double d5, double d6, double d7, String str, String str2, double d8) {
        this.a = mQString.toString();
        this.b = mQString2.toString();
        this.m = i5;
        this.t = d7;
        this.s = d6;
        this.q = d5;
        this.p = i6;
        this.o = d4;
        this.n = d3;
        this.l = z3;
        this.k = i4;
        this.h = i3;
        this.g = z2;
        this.f = i2;
        this.c = z;
        this.e = b;
        this.d = i;
        this.i = d;
        this.j = d2;
        this.u = str;
        this.v = str2;
        this.r = d8;
        mQString.e();
        mQString2.e();
    }
}
