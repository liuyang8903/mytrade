package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class km3 extends br3 implements ns3 {
    private static final km3 zza;
    private hr3 zze = br3.q();

    static {
        km3 km3Var = new km3();
        zza = km3Var;
        br3.u(km3.class, km3Var);
    }

    private km3() {
    }

    public static km3 B() {
        return zza;
    }

    public final List C() {
        return this.zze;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", mm3.class});
        }
        if (i2 == 3) {
            return new km3();
        }
        im3 im3Var = null;
        if (i2 == 4) {
            return new jm3(im3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zze.size();
    }
}
