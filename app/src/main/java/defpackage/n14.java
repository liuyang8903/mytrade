package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class n14 extends e74 implements q84 {
    private static final n14 zza;
    private int zze;
    private String zzf = "";
    private long zzg;

    static {
        n14 n14Var = new n14();
        zza = n14Var;
        e74.u(n14.class, n14Var);
    }

    private n14() {
    }

    static /* synthetic */ void B(n14 n14Var, String str) {
        str.getClass();
        n14Var.zze |= 1;
        n14Var.zzf = str;
    }

    static /* synthetic */ void C(n14 n14Var, long j) {
        n14Var.zze |= 2;
        n14Var.zzg = j;
    }

    public static m14 z() {
        return (m14) zza.v();
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new n14();
        }
        a14 a14Var = null;
        if (i2 == 4) {
            return new m14(a14Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
