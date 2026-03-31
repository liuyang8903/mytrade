package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class b34 extends e74 implements q84 {
    private static final b34 zza;
    private int zze;
    private int zzf;
    private k74 zzg = e74.q();
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private double zzk;

    static {
        b34 b34Var = new b34();
        zza = b34Var;
        e74.u(b34.class, b34Var);
    }

    private b34() {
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
        int a = z24.a(this.zzf);
        if (a == 0) {
            return 1;
        }
        return a;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", x24.a, "zzg", b34.class, "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new b34();
        }
        m24 m24Var = null;
        if (i2 == 4) {
            return new t24(m24Var);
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
