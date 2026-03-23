package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class bm3 extends br3 implements ns3 {
    private static final bm3 zza;
    private int zze;
    private int zzf = 1;
    private hr3 zzg = br3.q();

    static {
        bm3 bm3Var = new bm3();
        zza = bm3Var;
        br3.u(bm3.class, bm3Var);
    }

    private bm3() {
    }

    static /* synthetic */ void B(bm3 bm3Var, jl3 jl3Var) {
        jl3Var.getClass();
        hr3 hr3Var = bm3Var.zzg;
        if (!hr3Var.c()) {
            bm3Var.zzg = br3.r(hr3Var);
        }
        bm3Var.zzg.add(jl3Var);
    }

    public static zl3 z() {
        return (zl3) zza.v();
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zze", "zzf", am3.a, "zzg", jl3.class});
        }
        if (i2 == 3) {
            return new bm3();
        }
        wk3 wk3Var = null;
        if (i2 == 4) {
            return new zl3(wk3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
