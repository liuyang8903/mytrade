package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pk3 extends br3 implements ns3 {
    private static final pk3 zza;
    private int zze;
    private long zzf;
    private int zzh;
    private boolean zzm;
    private String zzg = "";
    private hr3 zzi = br3.q();
    private hr3 zzj = br3.q();
    private hr3 zzk = br3.q();
    private String zzl = "";
    private hr3 zzn = br3.q();
    private hr3 zzo = br3.q();
    private String zzp = "";

    static {
        pk3 pk3Var = new pk3();
        zza = pk3Var;
        br3.u(pk3.class, pk3Var);
    }

    private pk3() {
    }

    public static ok3 D() {
        return (ok3) zza.v();
    }

    public static pk3 F() {
        return zza;
    }

    static /* synthetic */ void M(pk3 pk3Var, int i, nk3 nk3Var) {
        nk3Var.getClass();
        hr3 hr3Var = pk3Var.zzj;
        if (!hr3Var.c()) {
            pk3Var.zzj = br3.r(hr3Var);
        }
        pk3Var.zzj.set(i, nk3Var);
    }

    public final int A() {
        return this.zzj.size();
    }

    public final long B() {
        return this.zzf;
    }

    public final nk3 C(int i) {
        return (nk3) this.zzj.get(i);
    }

    public final String G() {
        return this.zzg;
    }

    public final String H() {
        return this.zzp;
    }

    public final List I() {
        return this.zzk;
    }

    public final List J() {
        return this.zzo;
    }

    public final List K() {
        return this.zzn;
    }

    public final List L() {
        return this.zzi;
    }

    public final boolean O() {
        return this.zzm;
    }

    public final boolean P() {
        return (this.zze & 2) != 0;
    }

    public final boolean Q() {
        return (this.zze & 1) != 0;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", vk3.class, "zzj", nk3.class, "zzk", jj3.class, "zzl", "zzm", "zzn", om3.class, "zzo", lk3.class, "zzp"});
        }
        if (i2 == 3) {
            return new pk3();
        }
        ck3 ck3Var = null;
        if (i2 == 4) {
            return new ok3(ck3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzn.size();
    }
}
