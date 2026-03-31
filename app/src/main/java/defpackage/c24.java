package defpackage;

import java.util.List;
import net.metaquotes.channels.ChatMessage;
import okio.Segment;
import okio.internal.Buffer;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class c24 extends e74 implements q84 {
    public static final /* synthetic */ int zza = 0;
    private static final c24 zze;
    private boolean zzA;
    private long zzC;
    private int zzD;
    private boolean zzG;
    private int zzJ;
    private int zzK;
    private int zzL;
    private long zzN;
    private long zzO;
    private int zzR;
    private f24 zzT;
    private long zzV;
    private long zzW;
    private int zzZ;
    private boolean zzaa;
    private boolean zzac;
    private s14 zzad;
    private int zzf;
    private int zzg;
    private int zzh;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzt;
    private long zzx;
    private long zzy;
    private k74 zzi = e74.q();
    private k74 zzj = e74.q();
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";
    private String zzs = "";
    private String zzu = "";
    private String zzv = "";
    private String zzw = "";
    private String zzz = "";
    private String zzB = "";
    private String zzE = "";
    private String zzF = "";
    private k74 zzH = e74.q();
    private String zzI = "";
    private String zzM = "";
    private String zzP = "";
    private String zzQ = "";
    private String zzS = "";
    private i74 zzU = e74.n();
    private String zzX = "";
    private String zzY = "";
    private String zzab = "";
    private String zzae = "";
    private k74 zzaf = e74.q();
    private String zzag = "";

    static {
        c24 c24Var = new c24();
        zze = c24Var;
        e74.u(c24.class, c24Var);
    }

    private c24() {
    }

    static /* synthetic */ void A0(c24 c24Var, String str) {
        str.getClass();
        c24Var.zzg |= Segment.SIZE;
        c24Var.zzae = str;
    }

    static /* synthetic */ void B0(c24 c24Var) {
        c24Var.zzg &= -8193;
        c24Var.zzae = zze.zzae;
    }

    static /* synthetic */ void C0(c24 c24Var, Iterable iterable) {
        k74 k74Var = c24Var.zzaf;
        if (!k74Var.c()) {
            c24Var.zzaf = e74.r(k74Var);
        }
        k54.j(iterable, c24Var.zzaf);
    }

    static /* synthetic */ void E0(c24 c24Var, String str) {
        str.getClass();
        c24Var.zzg |= 16384;
        c24Var.zzag = str;
    }

    static /* synthetic */ void F0(c24 c24Var, int i) {
        c24Var.b1();
        c24Var.zzi.remove(i);
    }

    static /* synthetic */ void G0(c24 c24Var, int i, l24 l24Var) {
        l24Var.getClass();
        c24Var.c1();
        c24Var.zzj.set(i, l24Var);
    }

    static /* synthetic */ void H0(c24 c24Var, l24 l24Var) {
        l24Var.getClass();
        c24Var.c1();
        c24Var.zzj.add(l24Var);
    }

    static /* synthetic */ void I0(c24 c24Var, Iterable iterable) {
        c24Var.c1();
        k54.j(iterable, c24Var.zzj);
    }

    static /* synthetic */ void J0(c24 c24Var, int i) {
        c24Var.c1();
        c24Var.zzj.remove(i);
    }

    static /* synthetic */ void K0(c24 c24Var, long j) {
        c24Var.zzf |= 2;
        c24Var.zzk = j;
    }

    public static b24 K1() {
        return (b24) zze.v();
    }

    static /* synthetic */ void L0(c24 c24Var, long j) {
        c24Var.zzf |= 4;
        c24Var.zzl = j;
    }

    static /* synthetic */ void M0(c24 c24Var, long j) {
        c24Var.zzf |= 8;
        c24Var.zzm = j;
    }

    static /* synthetic */ void N0(c24 c24Var, long j) {
        c24Var.zzf |= 16;
        c24Var.zzn = j;
    }

    static /* synthetic */ void O(c24 c24Var) {
        c24Var.zzf &= Integer.MAX_VALUE;
        c24Var.zzP = zze.zzP;
    }

    static /* synthetic */ void O0(c24 c24Var) {
        c24Var.zzf &= -17;
        c24Var.zzn = 0L;
    }

    static /* synthetic */ void P(c24 c24Var, int i) {
        c24Var.zzg |= 2;
        c24Var.zzR = i;
    }

    static /* synthetic */ void P0(c24 c24Var, long j) {
        c24Var.zzf |= 32;
        c24Var.zzo = j;
    }

    static /* synthetic */ void Q(c24 c24Var, int i, l14 l14Var) {
        l14Var.getClass();
        c24Var.b1();
        c24Var.zzi.set(i, l14Var);
    }

    static /* synthetic */ void Q0(c24 c24Var) {
        c24Var.zzf &= -33;
        c24Var.zzo = 0L;
    }

    static /* synthetic */ void R(c24 c24Var, String str) {
        str.getClass();
        c24Var.zzg |= 4;
        c24Var.zzS = str;
    }

    static /* synthetic */ void R0(c24 c24Var, String str) {
        c24Var.zzf |= 64;
        c24Var.zzp = "android";
    }

    static /* synthetic */ void S(c24 c24Var, f24 f24Var) {
        f24Var.getClass();
        c24Var.zzT = f24Var;
        c24Var.zzg |= 8;
    }

    static /* synthetic */ void S0(c24 c24Var, String str) {
        str.getClass();
        c24Var.zzf |= ChatMessage.IS_IMAGE;
        c24Var.zzq = str;
    }

    static /* synthetic */ void T(c24 c24Var, Iterable iterable) {
        i74 i74Var = c24Var.zzU;
        if (!i74Var.c()) {
            int size = i74Var.size();
            c24Var.zzU = i74Var.l(size == 0 ? 10 : size + size);
        }
        k54.j(iterable, c24Var.zzU);
    }

    static /* synthetic */ void T0(c24 c24Var) {
        c24Var.zzf &= -129;
        c24Var.zzq = zze.zzq;
    }

    static /* synthetic */ void U(c24 c24Var, l14 l14Var) {
        l14Var.getClass();
        c24Var.b1();
        c24Var.zzi.add(l14Var);
    }

    static /* synthetic */ void U0(c24 c24Var, String str) {
        str.getClass();
        c24Var.zzf |= ChatMessage.NOT_SENT;
        c24Var.zzr = str;
    }

    static /* synthetic */ void V(c24 c24Var, long j) {
        c24Var.zzg |= 16;
        c24Var.zzV = j;
    }

    static /* synthetic */ void V0(c24 c24Var) {
        c24Var.zzf &= -257;
        c24Var.zzr = zze.zzr;
    }

    static /* synthetic */ void W(c24 c24Var, long j) {
        c24Var.zzg |= 32;
        c24Var.zzW = j;
    }

    static /* synthetic */ void W0(c24 c24Var, String str) {
        str.getClass();
        c24Var.zzf |= ChatMessage.OVERRIDE;
        c24Var.zzs = str;
    }

    static /* synthetic */ void X(c24 c24Var, String str) {
        c24Var.zzg |= ChatMessage.IS_IMAGE;
        c24Var.zzY = str;
    }

    static /* synthetic */ void X0(c24 c24Var, int i) {
        c24Var.zzf |= Segment.SHARE_MINIMUM;
        c24Var.zzt = i;
    }

    static /* synthetic */ void Y(c24 c24Var, Iterable iterable) {
        c24Var.b1();
        k54.j(iterable, c24Var.zzi);
    }

    static /* synthetic */ void Y0(c24 c24Var, String str) {
        str.getClass();
        c24Var.zzf |= 2048;
        c24Var.zzu = str;
    }

    static /* synthetic */ void Z0(c24 c24Var, String str) {
        str.getClass();
        c24Var.zzf |= Buffer.SEGMENTING_THRESHOLD;
        c24Var.zzv = str;
    }

    static /* synthetic */ void a0(c24 c24Var, String str) {
        str.getClass();
        c24Var.zzf |= Segment.SIZE;
        c24Var.zzw = str;
    }

    static /* synthetic */ void b0(c24 c24Var, long j) {
        c24Var.zzf |= 16384;
        c24Var.zzx = j;
    }

    private final void b1() {
        k74 k74Var = this.zzi;
        if (k74Var.c()) {
            return;
        }
        this.zzi = e74.r(k74Var);
    }

    static /* synthetic */ void c0(c24 c24Var, long j) {
        c24Var.zzf |= 32768;
        c24Var.zzy = 73000L;
    }

    private final void c1() {
        k74 k74Var = this.zzj;
        if (k74Var.c()) {
            return;
        }
        this.zzj = e74.r(k74Var);
    }

    static /* synthetic */ void d0(c24 c24Var, String str) {
        str.getClass();
        c24Var.zzf |= 65536;
        c24Var.zzz = str;
    }

    static /* synthetic */ void e0(c24 c24Var) {
        c24Var.zzf &= -65537;
        c24Var.zzz = zze.zzz;
    }

    static /* synthetic */ void f0(c24 c24Var, boolean z) {
        c24Var.zzf |= 131072;
        c24Var.zzA = z;
    }

    static /* synthetic */ void g0(c24 c24Var) {
        c24Var.zzf &= -131073;
        c24Var.zzA = false;
    }

    static /* synthetic */ void h0(c24 c24Var, String str) {
        str.getClass();
        c24Var.zzf |= 262144;
        c24Var.zzB = str;
    }

    static /* synthetic */ void i0(c24 c24Var) {
        c24Var.zzf &= -262145;
        c24Var.zzB = zze.zzB;
    }

    static /* synthetic */ void j0(c24 c24Var, long j) {
        c24Var.zzf |= 524288;
        c24Var.zzC = j;
    }

    static /* synthetic */ void k0(c24 c24Var, int i) {
        c24Var.zzf |= 1048576;
        c24Var.zzD = i;
    }

    static /* synthetic */ void l0(c24 c24Var, String str) {
        c24Var.zzf |= 2097152;
        c24Var.zzE = str;
    }

    static /* synthetic */ void m0(c24 c24Var) {
        c24Var.zzf &= -2097153;
        c24Var.zzE = zze.zzE;
    }

    static /* synthetic */ void n0(c24 c24Var, String str) {
        str.getClass();
        c24Var.zzf |= 4194304;
        c24Var.zzF = str;
    }

    static /* synthetic */ void o0(c24 c24Var, boolean z) {
        c24Var.zzf |= 8388608;
        c24Var.zzG = z;
    }

    static /* synthetic */ void p0(c24 c24Var, Iterable iterable) {
        k74 k74Var = c24Var.zzH;
        if (!k74Var.c()) {
            c24Var.zzH = e74.r(k74Var);
        }
        k54.j(iterable, c24Var.zzH);
    }

    static /* synthetic */ void r0(c24 c24Var, String str) {
        str.getClass();
        c24Var.zzf |= 16777216;
        c24Var.zzI = str;
    }

    static /* synthetic */ void s0(c24 c24Var, int i) {
        c24Var.zzf |= 33554432;
        c24Var.zzJ = i;
    }

    static /* synthetic */ void t0(c24 c24Var, int i) {
        c24Var.zzf |= 1;
        c24Var.zzh = 1;
    }

    static /* synthetic */ void u0(c24 c24Var) {
        c24Var.zzf &= -268435457;
        c24Var.zzM = zze.zzM;
    }

    static /* synthetic */ void v0(c24 c24Var, long j) {
        c24Var.zzf |= 536870912;
        c24Var.zzN = j;
    }

    public final String A() {
        return this.zzY;
    }

    public final long A1() {
        return this.zzC;
    }

    public final String B() {
        return this.zzr;
    }

    public final long B1() {
        return this.zzV;
    }

    public final String C() {
        return this.zzP;
    }

    public final long C1() {
        return this.zzm;
    }

    public final String D() {
        return this.zzI;
    }

    public final long D1() {
        return this.zzx;
    }

    public final String E() {
        return this.zzF;
    }

    public final long E1() {
        return this.zzo;
    }

    public final String F() {
        return this.zzE;
    }

    public final long F1() {
        return this.zzn;
    }

    public final String G() {
        return this.zzq;
    }

    public final long G1() {
        return this.zzl;
    }

    public final String H() {
        return this.zzp;
    }

    public final long H1() {
        return this.zzk;
    }

    public final String I() {
        return this.zzz;
    }

    public final long I1() {
        return this.zzy;
    }

    public final String J() {
        return this.zzae;
    }

    public final l14 J1(int i) {
        return (l14) this.zzi.get(i);
    }

    public final String K() {
        return this.zzs;
    }

    public final List L() {
        return this.zzH;
    }

    public final List M() {
        return this.zzi;
    }

    public final l24 M1(int i) {
        return (l24) this.zzj.get(i);
    }

    public final List N() {
        return this.zzj;
    }

    public final String N1() {
        return this.zzS;
    }

    public final String O1() {
        return this.zzv;
    }

    public final String P1() {
        return this.zzB;
    }

    public final String Q1() {
        return this.zzu;
    }

    public final int Z() {
        return this.zzJ;
    }

    public final int a1() {
        return this.zzD;
    }

    public final boolean d1() {
        return (this.zzf & 536870912) != 0;
    }

    public final boolean e1() {
        return (this.zzg & ChatMessage.IS_IMAGE) != 0;
    }

    public final boolean f1() {
        return (this.zzf & 524288) != 0;
    }

    public final boolean g1() {
        return (this.zzg & 16) != 0;
    }

    public final boolean h1() {
        return (this.zzf & 8) != 0;
    }

    public final boolean i1() {
        return (this.zzf & 16384) != 0;
    }

    public final boolean j1() {
        return (this.zzf & 131072) != 0;
    }

    public final boolean k1() {
        return (this.zzf & 32) != 0;
    }

    public final boolean l1() {
        return (this.zzf & 16) != 0;
    }

    public final boolean m1() {
        return (this.zzf & 1) != 0;
    }

    public final boolean n1() {
        return (this.zzg & 2) != 0;
    }

    public final boolean o1() {
        return (this.zzf & 8388608) != 0;
    }

    public final boolean p1() {
        return (this.zzg & Segment.SIZE) != 0;
    }

    public final boolean q1() {
        return (this.zzf & 4) != 0;
    }

    public final boolean r1() {
        return (this.zzf & Segment.SHARE_MINIMUM) != 0;
    }

    public final boolean s1() {
        return (this.zzf & 2) != 0;
    }

    public final boolean t1() {
        return (this.zzf & 32768) != 0;
    }

    public final int u1() {
        return this.zzi.size();
    }

    public final int v1() {
        return this.zzh;
    }

    public final boolean w0() {
        return this.zzA;
    }

    public final int w1() {
        return this.zzR;
    }

    public final boolean x0() {
        return this.zzG;
    }

    public final int x1() {
        return this.zzt;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zze, "\u00014\u0000\u0002\u0001A4\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5ဌ(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.", new Object[]{"zzf", "zzg", "zzh", "zzi", l14.class, "zzj", l24.class, "zzk", "zzl", "zzm", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzn", "zzG", "zzH", g14.class, "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", "zzY", "zzZ", c14.a, "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag"});
        }
        if (i2 == 3) {
            return new c24();
        }
        a14 a14Var = null;
        if (i2 == 4) {
            return new b24(a14Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final boolean y0() {
        return (this.zzf & 33554432) != 0;
    }

    public final int y1() {
        return this.zzj.size();
    }

    public final String z() {
        return this.zzw;
    }

    public final boolean z0() {
        return (this.zzf & 1048576) != 0;
    }

    public final long z1() {
        return this.zzN;
    }
}
