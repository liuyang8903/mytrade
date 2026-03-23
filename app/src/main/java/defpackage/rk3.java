package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class rk3 extends br3 implements ns3 {
    private static final rk3 zza;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    static {
        rk3 rk3Var = new rk3();
        zza = rk3Var;
        br3.u(rk3.class, rk3Var);
    }

    private rk3() {
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new rk3();
        }
        ck3 ck3Var = null;
        if (i2 == 4) {
            return new qk3(ck3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
