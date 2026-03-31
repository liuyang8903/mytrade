package com.google.android.gms.measurement.internal;

import android.util.Log;
import okio.Segment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class g3 implements Runnable {
    final /* synthetic */ int m;
    final /* synthetic */ String n;
    final /* synthetic */ Object o;
    final /* synthetic */ Object p;
    final /* synthetic */ Object q;
    final /* synthetic */ j3 r;

    g3(j3 j3Var, int i, String str, Object obj, Object obj2, Object obj3) {
        this.r = j3Var;
        this.m = i;
        this.n = str;
        this.o = obj;
        this.p = obj2;
        this.q = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        long j;
        char c2;
        long j2;
        x3 F = this.r.a.F();
        if (!F.n()) {
            Log.println(6, this.r.C(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        j3 j3Var = this.r;
        c = j3Var.c;
        if (c == 0) {
            if (j3Var.a.z().H()) {
                j3 j3Var2 = this.r;
                j3Var2.a.d();
                j3Var2.c = 'C';
            } else {
                j3 j3Var3 = this.r;
                j3Var3.a.d();
                j3Var3.c = 'c';
            }
        }
        j3 j3Var4 = this.r;
        j = j3Var4.d;
        if (j < 0) {
            j3Var4.a.z().q();
            j3Var4.d = 73000L;
        }
        char charAt = "01VDIWEA?".charAt(this.m);
        j3 j3Var5 = this.r;
        c2 = j3Var5.c;
        j2 = j3Var5.d;
        String str = "2" + charAt + c2 + j2 + ":" + j3.A(true, this.n, this.o, this.p, this.q);
        if (str.length() > 1024) {
            str = this.n.substring(0, Segment.SHARE_MINIMUM);
        }
        v3 v3Var = F.d;
        if (v3Var != null) {
            v3Var.b(str, 1L);
        }
    }
}
