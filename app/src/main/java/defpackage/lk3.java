package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class lk3 extends br3 implements ns3 {
    private static final lk3 zza;
    private int zze;
    private String zzf = "";
    private hr3 zzg = br3.q();
    private boolean zzh;

    static {
        lk3 lk3Var = new lk3();
        zza = lk3Var;
        br3.u(lk3.class, lk3Var);
    }

    private lk3() {
    }

    public final String A() {
        return this.zzf;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", rk3.class, "zzh"});
        }
        if (i2 == 3) {
            return new lk3();
        }
        ck3 ck3Var = null;
        if (i2 == 4) {
            return new dk3(ck3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
