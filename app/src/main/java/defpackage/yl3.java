package defpackage;

import java.util.List;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class yl3 extends br3 implements ns3 {
    public static final /* synthetic */ int zza = 0;
    private static final yl3 zze;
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
    private bm3 zzT;
    private long zzV;
    private long zzW;
    private int zzZ;
    private boolean zzaa;
    private boolean zzac;
    private ol3 zzad;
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
    private hr3 zzi = br3.q();
    private hr3 zzj = br3.q();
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
    private hr3 zzH = br3.q();
    private String zzI = "";
    private String zzM = "";
    private String zzP = "";
    private String zzQ = "";
    private String zzS = "";
    private fr3 zzU = br3.n();
    private String zzX = "";
    private String zzY = "";
    private String zzab = "";
    private String zzae = "";
    private hr3 zzaf = br3.q();
    private String zzag = "";

    static {
        yl3 yl3Var = new yl3();
        zze = yl3Var;
        br3.u(yl3.class, yl3Var);
    }

    private yl3() {
    }

    static /* synthetic */ void A0(yl3 yl3Var, String str) {
        str.getClass();
        yl3Var.zzg |= 8192;
        yl3Var.zzae = str;
    }

    static /* synthetic */ void B0(yl3 yl3Var) {
        yl3Var.zzg &= -8193;
        yl3Var.zzae = zze.zzae;
    }

    static /* synthetic */ void C0(yl3 yl3Var, Iterable iterable) {
        hr3 hr3Var = yl3Var.zzaf;
        if (!hr3Var.c()) {
            yl3Var.zzaf = br3.r(hr3Var);
        }
        hp3.k(iterable, yl3Var.zzaf);
    }

    static /* synthetic */ void E0(yl3 yl3Var, String str) {
        str.getClass();
        yl3Var.zzg |= 16384;
        yl3Var.zzag = str;
    }

    static /* synthetic */ void F0(yl3 yl3Var, int i) {
        yl3Var.b1();
        yl3Var.zzi.remove(i);
    }

    static /* synthetic */ void G0(yl3 yl3Var, int i, hm3 hm3Var) {
        hm3Var.getClass();
        yl3Var.c1();
        yl3Var.zzj.set(i, hm3Var);
    }

    static /* synthetic */ void H0(yl3 yl3Var, hm3 hm3Var) {
        hm3Var.getClass();
        yl3Var.c1();
        yl3Var.zzj.add(hm3Var);
    }

    static /* synthetic */ void I0(yl3 yl3Var, Iterable iterable) {
        yl3Var.c1();
        hp3.k(iterable, yl3Var.zzj);
    }

    static /* synthetic */ void J0(yl3 yl3Var, int i) {
        yl3Var.c1();
        yl3Var.zzj.remove(i);
    }

    static /* synthetic */ void K0(yl3 yl3Var, long j) {
        yl3Var.zzf |= 2;
        yl3Var.zzk = j;
    }

    public static xl3 K1() {
        return (xl3) zze.v();
    }

    static /* synthetic */ void L0(yl3 yl3Var, long j) {
        yl3Var.zzf |= 4;
        yl3Var.zzl = j;
    }

    static /* synthetic */ void M0(yl3 yl3Var, long j) {
        yl3Var.zzf |= 8;
        yl3Var.zzm = j;
    }

    static /* synthetic */ void N0(yl3 yl3Var, long j) {
        yl3Var.zzf |= 16;
        yl3Var.zzn = j;
    }

    static /* synthetic */ void O(yl3 yl3Var) {
        yl3Var.zzf &= Integer.MAX_VALUE;
        yl3Var.zzP = zze.zzP;
    }

    static /* synthetic */ void O0(yl3 yl3Var) {
        yl3Var.zzf &= -17;
        yl3Var.zzn = 0L;
    }

    static /* synthetic */ void P(yl3 yl3Var, int i) {
        yl3Var.zzg |= 2;
        yl3Var.zzR = i;
    }

    static /* synthetic */ void P0(yl3 yl3Var, long j) {
        yl3Var.zzf |= 32;
        yl3Var.zzo = j;
    }

    static /* synthetic */ void Q(yl3 yl3Var, int i, hl3 hl3Var) {
        hl3Var.getClass();
        yl3Var.b1();
        yl3Var.zzi.set(i, hl3Var);
    }

    static /* synthetic */ void Q0(yl3 yl3Var) {
        yl3Var.zzf &= -33;
        yl3Var.zzo = 0L;
    }

    static /* synthetic */ void R(yl3 yl3Var, String str) {
        str.getClass();
        yl3Var.zzg |= 4;
        yl3Var.zzS = str;
    }

    static /* synthetic */ void R0(yl3 yl3Var, String str) {
        yl3Var.zzf |= 64;
        yl3Var.zzp = "android";
    }

    static /* synthetic */ void S(yl3 yl3Var, bm3 bm3Var) {
        bm3Var.getClass();
        yl3Var.zzT = bm3Var;
        yl3Var.zzg |= 8;
    }

    static /* synthetic */ void S0(yl3 yl3Var, String str) {
        str.getClass();
        yl3Var.zzf |= ChatMessage.IS_IMAGE;
        yl3Var.zzq = str;
    }

    static /* synthetic */ void T(yl3 yl3Var, Iterable iterable) {
        fr3 fr3Var = yl3Var.zzU;
        if (!fr3Var.c()) {
            int size = fr3Var.size();
            yl3Var.zzU = fr3Var.j(size == 0 ? 10 : size + size);
        }
        hp3.k(iterable, yl3Var.zzU);
    }

    static /* synthetic */ void T0(yl3 yl3Var) {
        yl3Var.zzf &= -129;
        yl3Var.zzq = zze.zzq;
    }

    static /* synthetic */ void U(yl3 yl3Var, hl3 hl3Var) {
        hl3Var.getClass();
        yl3Var.b1();
        yl3Var.zzi.add(hl3Var);
    }

    static /* synthetic */ void U0(yl3 yl3Var, String str) {
        str.getClass();
        yl3Var.zzf |= ChatMessage.NOT_SENT;
        yl3Var.zzr = str;
    }

    static /* synthetic */ void V(yl3 yl3Var, long j) {
        yl3Var.zzg |= 16;
        yl3Var.zzV = j;
    }

    static /* synthetic */ void V0(yl3 yl3Var) {
        yl3Var.zzf &= -257;
        yl3Var.zzr = zze.zzr;
    }

    static /* synthetic */ void W(yl3 yl3Var, long j) {
        yl3Var.zzg |= 32;
        yl3Var.zzW = j;
    }

    static /* synthetic */ void W0(yl3 yl3Var, String str) {
        str.getClass();
        yl3Var.zzf |= ChatMessage.OVERRIDE;
        yl3Var.zzs = str;
    }

    static /* synthetic */ void X(yl3 yl3Var, String str) {
        yl3Var.zzg |= ChatMessage.IS_IMAGE;
        yl3Var.zzY = str;
    }

    static /* synthetic */ void X0(yl3 yl3Var, int i) {
        yl3Var.zzf |= 1024;
        yl3Var.zzt = i;
    }

    static /* synthetic */ void Y(yl3 yl3Var, Iterable iterable) {
        yl3Var.b1();
        hp3.k(iterable, yl3Var.zzi);
    }

    static /* synthetic */ void Y0(yl3 yl3Var, String str) {
        str.getClass();
        yl3Var.zzf |= 2048;
        yl3Var.zzu = str;
    }

    static /* synthetic */ void Z0(yl3 yl3Var, String str) {
        str.getClass();
        yl3Var.zzf |= 4096;
        yl3Var.zzv = str;
    }

    static /* synthetic */ void a0(yl3 yl3Var, String str) {
        str.getClass();
        yl3Var.zzf |= 8192;
        yl3Var.zzw = str;
    }

    static /* synthetic */ void b0(yl3 yl3Var, long j) {
        yl3Var.zzf |= 16384;
        yl3Var.zzx = j;
    }

    private final void b1() {
        hr3 hr3Var = this.zzi;
        if (hr3Var.c()) {
            return;
        }
        this.zzi = br3.r(hr3Var);
    }

    static /* synthetic */ void c0(yl3 yl3Var, long j) {
        yl3Var.zzf |= 32768;
        yl3Var.zzy = 73000L;
    }

    private final void c1() {
        hr3 hr3Var = this.zzj;
        if (hr3Var.c()) {
            return;
        }
        this.zzj = br3.r(hr3Var);
    }

    static /* synthetic */ void d0(yl3 yl3Var, String str) {
        str.getClass();
        yl3Var.zzf |= 65536;
        yl3Var.zzz = str;
    }

    static /* synthetic */ void e0(yl3 yl3Var) {
        yl3Var.zzf &= -65537;
        yl3Var.zzz = zze.zzz;
    }

    static /* synthetic */ void f0(yl3 yl3Var, boolean z) {
        yl3Var.zzf |= 131072;
        yl3Var.zzA = z;
    }

    static /* synthetic */ void g0(yl3 yl3Var) {
        yl3Var.zzf &= -131073;
        yl3Var.zzA = false;
    }

    static /* synthetic */ void h0(yl3 yl3Var, String str) {
        str.getClass();
        yl3Var.zzf |= 262144;
        yl3Var.zzB = str;
    }

    static /* synthetic */ void i0(yl3 yl3Var) {
        yl3Var.zzf &= -262145;
        yl3Var.zzB = zze.zzB;
    }

    static /* synthetic */ void j0(yl3 yl3Var, long j) {
        yl3Var.zzf |= 524288;
        yl3Var.zzC = j;
    }

    static /* synthetic */ void k0(yl3 yl3Var, int i) {
        yl3Var.zzf |= 1048576;
        yl3Var.zzD = i;
    }

    static /* synthetic */ void l0(yl3 yl3Var, String str) {
        yl3Var.zzf |= 2097152;
        yl3Var.zzE = str;
    }

    static /* synthetic */ void m0(yl3 yl3Var) {
        yl3Var.zzf &= -2097153;
        yl3Var.zzE = zze.zzE;
    }

    static /* synthetic */ void n0(yl3 yl3Var, String str) {
        str.getClass();
        yl3Var.zzf |= 4194304;
        yl3Var.zzF = str;
    }

    static /* synthetic */ void o0(yl3 yl3Var, boolean z) {
        yl3Var.zzf |= 8388608;
        yl3Var.zzG = z;
    }

    static /* synthetic */ void p0(yl3 yl3Var, Iterable iterable) {
        hr3 hr3Var = yl3Var.zzH;
        if (!hr3Var.c()) {
            yl3Var.zzH = br3.r(hr3Var);
        }
        hp3.k(iterable, yl3Var.zzH);
    }

    static /* synthetic */ void r0(yl3 yl3Var, String str) {
        str.getClass();
        yl3Var.zzf |= 16777216;
        yl3Var.zzI = str;
    }

    static /* synthetic */ void s0(yl3 yl3Var, int i) {
        yl3Var.zzf |= 33554432;
        yl3Var.zzJ = i;
    }

    static /* synthetic */ void t0(yl3 yl3Var, int i) {
        yl3Var.zzf |= 1;
        yl3Var.zzh = 1;
    }

    static /* synthetic */ void u0(yl3 yl3Var) {
        yl3Var.zzf &= -268435457;
        yl3Var.zzM = zze.zzM;
    }

    static /* synthetic */ void v0(yl3 yl3Var, long j) {
        yl3Var.zzf |= 536870912;
        yl3Var.zzN = j;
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

    public final hl3 J1(int i) {
        return (hl3) this.zzi.get(i);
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

    public final hm3 M1(int i) {
        return (hm3) this.zzj.get(i);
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
        return (this.zzg & 8192) != 0;
    }

    public final boolean q1() {
        return (this.zzf & 4) != 0;
    }

    public final boolean r1() {
        return (this.zzf & 1024) != 0;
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

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zze, "\u00014\u0000\u0002\u0001A4\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5ဌ(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.", new Object[]{"zzf", "zzg", "zzh", "zzi", hl3.class, "zzj", hm3.class, "zzk", "zzl", "zzm", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzn", "zzG", "zzH", cl3.class, "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", "zzY", "zzZ", yk3.a, "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag"});
        }
        if (i2 == 3) {
            return new yl3();
        }
        wk3 wk3Var = null;
        if (i2 == 4) {
            return new xl3(wk3Var);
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
