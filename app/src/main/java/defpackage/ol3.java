package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ol3 extends br3 implements ns3 {
    private static final ol3 zza;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private al3 zzh;

    static {
        ol3 ol3Var = new ol3();
        zza = ol3Var;
        br3.u(ol3.class, ol3Var);
    }

    private ol3() {
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new ol3();
        }
        wk3 wk3Var = null;
        if (i2 == 4) {
            return new nl3(wk3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
