package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class jj3 extends br3 implements ns3 {
    private static final jj3 zza;
    private int zze;
    private int zzf;
    private hr3 zzg = br3.q();
    private hr3 zzh = br3.q();
    private boolean zzi;
    private boolean zzj;

    static {
        jj3 jj3Var = new jj3();
        zza = jj3Var;
        br3.u(jj3.class, jj3Var);
    }

    private jj3() {
    }

    static /* synthetic */ void H(jj3 jj3Var, int i, wj3 wj3Var) {
        wj3Var.getClass();
        hr3 hr3Var = jj3Var.zzg;
        if (!hr3Var.c()) {
            jj3Var.zzg = br3.r(hr3Var);
        }
        jj3Var.zzg.set(i, wj3Var);
    }

    static /* synthetic */ void I(jj3 jj3Var, int i, mj3 mj3Var) {
        mj3Var.getClass();
        hr3 hr3Var = jj3Var.zzh;
        if (!hr3Var.c()) {
            jj3Var.zzh = br3.r(hr3Var);
        }
        jj3Var.zzh.set(i, mj3Var);
    }

    public final int A() {
        return this.zzh.size();
    }

    public final int B() {
        return this.zzg.size();
    }

    public final mj3 D(int i) {
        return (mj3) this.zzh.get(i);
    }

    public final wj3 E(int i) {
        return (wj3) this.zzg.get(i);
    }

    public final List F() {
        return this.zzh;
    }

    public final List G() {
        return this.zzg;
    }

    public final boolean J() {
        return (this.zze & 1) != 0;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", wj3.class, "zzh", mj3.class, "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new jj3();
        }
        hj3 hj3Var = null;
        if (i2 == 4) {
            return new ij3(hj3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzf;
    }
}
