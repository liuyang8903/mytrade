package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class om3 extends br3 implements ns3 {
    private static final om3 zza;
    private int zze;
    private hr3 zzf = br3.q();
    private km3 zzg;

    static {
        om3 om3Var = new om3();
        zza = om3Var;
        br3.u(om3.class, om3Var);
    }

    private om3() {
    }

    public final List B() {
        return this.zzf;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", xm3.class, "zzg"});
        }
        if (i2 == 3) {
            return new om3();
        }
        im3 im3Var = null;
        if (i2 == 4) {
            return new nm3(im3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final km3 z() {
        km3 km3Var = this.zzg;
        return km3Var == null ? km3.B() : km3Var;
    }
}
