package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class xm3 extends br3 implements ns3 {
    private static final xm3 zza;
    private int zze;
    private int zzf;
    private hr3 zzg = br3.q();
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private double zzk;

    static {
        xm3 xm3Var = new xm3();
        zza = xm3Var;
        br3.u(xm3.class, xm3Var);
    }

    private xm3() {
    }

    public final String B() {
        return this.zzh;
    }

    public final String C() {
        return this.zzi;
    }

    public final List D() {
        return this.zzg;
    }

    public final boolean E() {
        return this.zzj;
    }

    public final boolean F() {
        return (this.zze & 8) != 0;
    }

    public final boolean G() {
        return (this.zze & 16) != 0;
    }

    public final boolean H() {
        return (this.zze & 4) != 0;
    }

    public final int I() {
        int a = vm3.a(this.zzf);
        if (a == 0) {
            return 1;
        }
        return a;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", tm3.a, "zzg", xm3.class, "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new xm3();
        }
        im3 im3Var = null;
        if (i2 == 4) {
            return new pm3(im3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final double z() {
        return this.zzk;
    }
}
