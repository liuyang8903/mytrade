package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class mm3 extends br3 implements ns3 {
    private static final mm3 zza;
    private int zze;
    private String zzf = "";
    private hr3 zzg = br3.q();

    static {
        mm3 mm3Var = new mm3();
        zza = mm3Var;
        br3.u(mm3.class, mm3Var);
    }

    private mm3() {
    }

    public final String A() {
        return this.zzf;
    }

    public final List B() {
        return this.zzg;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", xm3.class});
        }
        if (i2 == 3) {
            return new mm3();
        }
        im3 im3Var = null;
        if (i2 == 4) {
            return new lm3(im3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
