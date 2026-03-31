package com.google.android.gms.measurement.internal;

import defpackage.ts3;
import defpackage.x42;
import java.math.BigInteger;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class b3 extends u3 {
    private String c;
    private String d;
    private int e;
    private String f;
    private String g;
    private long h;
    private final long i;
    private List j;
    private String k;
    private int l;
    private String m;
    private String n;
    private String o;
    private long p;
    private String q;

    b3(n4 n4Var, long j) {
        super(n4Var);
        this.p = 0L;
        this.q = null;
        this.i = j;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:0|1|(1:3)(6:66|67|(1:69)(2:84|(1:86))|70|71|(20:73|(1:75)(1:82)|77|78|5|(1:65)(1:9)|10|11|13|(1:15)|16|17|(1:19)|20|(3:22|(1:24)(1:26)|25)|(3:28|(1:30)(1:33)|31)|34|(3:36|(1:38)(3:45|(3:48|(1:50)(1:51)|46)|52)|(2:40|41)(2:43|44))|53|(0)(0)))|4|5|(1:7)|65|10|11|13|(0)|16|17|(0)|20|(0)|(0)|34|(0)|53|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01bb, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01de, code lost:
    
        r11.a.b().r().c("Fetching Google App Id failed with exception. appId", com.google.android.gms.measurement.internal.j3.z(r0), r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0194 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:17:0x0173, B:20:0x018c, B:22:0x0194, B:25:0x01b2, B:26:0x01ae, B:28:0x01bf, B:30:0x01d5, B:31:0x01da, B:33:0x01d8), top: B:16:0x0173 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01bf A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:17:0x0173, B:20:0x018c, B:22:0x0194, B:25:0x01b2, B:26:0x01ae, B:28:0x01bf, B:30:0x01d5, B:31:0x01da, B:33:0x01d8), top: B:16:0x0173 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00b6  */
    @Override // com.google.android.gms.measurement.internal.u3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void l() {
        /*
            Method dump skipped, instructions count: 614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.b3.l():void");
    }

    @Override // com.google.android.gms.measurement.internal.u3
    protected final boolean n() {
        return true;
    }

    final int o() {
        i();
        return this.l;
    }

    final int p() {
        i();
        return this.e;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 com.google.android.gms.measurement.internal.zzq, still in use, count: 2, list:
          (r2v0 com.google.android.gms.measurement.internal.zzq) from 0x019a: MOVE (r21v1 com.google.android.gms.measurement.internal.zzq) = (r2v0 com.google.android.gms.measurement.internal.zzq) (LINE:411)
          (r2v0 com.google.android.gms.measurement.internal.zzq) from 0x0195: MOVE (r21v4 com.google.android.gms.measurement.internal.zzq) = (r2v0 com.google.android.gms.measurement.internal.zzq) (LINE:406)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    final com.google.android.gms.measurement.internal.zzq q(java.lang.String r34) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.b3.q(java.lang.String):com.google.android.gms.measurement.internal.zzq");
    }

    final String r() {
        i();
        return this.n;
    }

    final String s() {
        i();
        x42.l(this.c);
        return this.c;
    }

    final String t() {
        h();
        i();
        x42.l(this.m);
        return this.m;
    }

    final List u() {
        return this.j;
    }

    final void v() {
        String format;
        h();
        if (this.a.F().q().i(ts3.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            this.a.N().u().nextBytes(bArr);
            format = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            this.a.b().q().a("Analytics Storage consent is not granted");
            format = null;
        }
        this.a.b().q().a(String.format("Resetting session stitching token to %s", format == null ? "null" : "not null"));
        this.o = format;
        this.p = this.a.c().a();
    }

    final boolean w(String str) {
        String str2 = this.q;
        boolean z = false;
        if (str2 != null && !str2.equals(str)) {
            z = true;
        }
        this.q = str;
        return z;
    }
}
