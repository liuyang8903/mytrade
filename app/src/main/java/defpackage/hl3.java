package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class hl3 extends br3 implements ns3 {
    private static final hl3 zza;
    private int zze;
    private hr3 zzf = br3.q();
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    static {
        hl3 hl3Var = new hl3();
        zza = hl3Var;
        br3.u(hl3.class, hl3Var);
    }

    private hl3() {
    }

    public static gl3 D() {
        return (gl3) zza.v();
    }

    static /* synthetic */ void I(hl3 hl3Var, int i, ml3 ml3Var) {
        ml3Var.getClass();
        hl3Var.T();
        hl3Var.zzf.set(i, ml3Var);
    }

    static /* synthetic */ void J(hl3 hl3Var, ml3 ml3Var) {
        ml3Var.getClass();
        hl3Var.T();
        hl3Var.zzf.add(ml3Var);
    }

    static /* synthetic */ void K(hl3 hl3Var, Iterable iterable) {
        hl3Var.T();
        hp3.k(iterable, hl3Var.zzf);
    }

    static /* synthetic */ void M(hl3 hl3Var, int i) {
        hl3Var.T();
        hl3Var.zzf.remove(i);
    }

    static /* synthetic */ void N(hl3 hl3Var, String str) {
        str.getClass();
        hl3Var.zze |= 1;
        hl3Var.zzg = str;
    }

    static /* synthetic */ void O(hl3 hl3Var, long j) {
        hl3Var.zze |= 2;
        hl3Var.zzh = j;
    }

    static /* synthetic */ void P(hl3 hl3Var, long j) {
        hl3Var.zze |= 4;
        hl3Var.zzi = j;
    }

    private final void T() {
        hr3 hr3Var = this.zzf;
        if (hr3Var.c()) {
            return;
        }
        this.zzf = br3.r(hr3Var);
    }

    public final int A() {
        return this.zzf.size();
    }

    public final long B() {
        return this.zzi;
    }

    public final long C() {
        return this.zzh;
    }

    public final ml3 F(int i) {
        return (ml3) this.zzf.get(i);
    }

    public final String G() {
        return this.zzg;
    }

    public final List H() {
        return this.zzf;
    }

    public final boolean Q() {
        return (this.zze & 8) != 0;
    }

    public final boolean R() {
        return (this.zze & 4) != 0;
    }

    public final boolean S() {
        return (this.zze & 2) != 0;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", ml3.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new hl3();
        }
        wk3 wk3Var = null;
        if (i2 == 4) {
            return new gl3(wk3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzj;
    }
}
