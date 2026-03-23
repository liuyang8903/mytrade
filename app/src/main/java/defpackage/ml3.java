package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ml3 extends br3 implements ns3 {
    private static final ml3 zza;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = "";
    private String zzg = "";
    private hr3 zzk = br3.q();

    static {
        ml3 ml3Var = new ml3();
        zza = ml3Var;
        br3.u(ml3.class, ml3Var);
    }

    private ml3() {
    }

    public static kl3 D() {
        return (kl3) zza.v();
    }

    static /* synthetic */ void I(ml3 ml3Var, String str) {
        str.getClass();
        ml3Var.zze |= 1;
        ml3Var.zzf = str;
    }

    static /* synthetic */ void J(ml3 ml3Var, String str) {
        str.getClass();
        ml3Var.zze |= 2;
        ml3Var.zzg = str;
    }

    static /* synthetic */ void K(ml3 ml3Var) {
        ml3Var.zze &= -3;
        ml3Var.zzg = zza.zzg;
    }

    static /* synthetic */ void L(ml3 ml3Var, long j) {
        ml3Var.zze |= 4;
        ml3Var.zzh = j;
    }

    static /* synthetic */ void M(ml3 ml3Var) {
        ml3Var.zze &= -5;
        ml3Var.zzh = 0L;
    }

    static /* synthetic */ void N(ml3 ml3Var, double d) {
        ml3Var.zze |= 16;
        ml3Var.zzj = d;
    }

    static /* synthetic */ void O(ml3 ml3Var) {
        ml3Var.zze &= -17;
        ml3Var.zzj = 0.0d;
    }

    static /* synthetic */ void P(ml3 ml3Var, ml3 ml3Var2) {
        ml3Var2.getClass();
        ml3Var.X();
        ml3Var.zzk.add(ml3Var2);
    }

    static /* synthetic */ void Q(ml3 ml3Var, Iterable iterable) {
        ml3Var.X();
        hp3.k(iterable, ml3Var.zzk);
    }

    private final void X() {
        hr3 hr3Var = this.zzk;
        if (hr3Var.c()) {
            return;
        }
        this.zzk = br3.r(hr3Var);
    }

    public final float A() {
        return this.zzi;
    }

    public final int B() {
        return this.zzk.size();
    }

    public final long C() {
        return this.zzh;
    }

    public final String F() {
        return this.zzf;
    }

    public final String G() {
        return this.zzg;
    }

    public final List H() {
        return this.zzk;
    }

    public final boolean S() {
        return (this.zze & 16) != 0;
    }

    public final boolean T() {
        return (this.zze & 8) != 0;
    }

    public final boolean U() {
        return (this.zze & 4) != 0;
    }

    public final boolean V() {
        return (this.zze & 1) != 0;
    }

    public final boolean W() {
        return (this.zze & 2) != 0;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", ml3.class});
        }
        if (i2 == 3) {
            return new ml3();
        }
        wk3 wk3Var = null;
        if (i2 == 4) {
            return new kl3(wk3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final double z() {
        return this.zzj;
    }
}
