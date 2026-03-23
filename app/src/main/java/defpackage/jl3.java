package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class jl3 extends br3 implements ns3 {
    private static final jl3 zza;
    private int zze;
    private String zzf = "";
    private long zzg;

    static {
        jl3 jl3Var = new jl3();
        zza = jl3Var;
        br3.u(jl3.class, jl3Var);
    }

    private jl3() {
    }

    static /* synthetic */ void B(jl3 jl3Var, String str) {
        str.getClass();
        jl3Var.zze |= 1;
        jl3Var.zzf = str;
    }

    static /* synthetic */ void C(jl3 jl3Var, long j) {
        jl3Var.zze |= 2;
        jl3Var.zzg = j;
    }

    public static il3 z() {
        return (il3) zza.v();
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new jl3();
        }
        wk3 wk3Var = null;
        if (i2 == 4) {
            return new il3(wk3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
