package defpackage;

import android.graphics.Bitmap;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.EnrichMessageTag;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class cl0 implements n11 {
    private long a;
    private long b;
    private long c;
    private long d;
    private String e;
    private long f;
    private int g;
    private boolean h;
    private String i;
    private int[] j;
    private Integer k;
    private Integer l;
    private int m;
    private List n;
    private List o;
    private cl0 p;
    private EnrichMessageTag q;
    private Bitmap r;
    private boolean s;
    private ChatUser t;

    public void A(Bitmap bitmap) {
        this.r = bitmap;
    }

    public void B(List list) {
        this.o = list;
    }

    public void C(int i) {
        this.g = i;
    }

    public void D(long j) {
        this.a = j;
    }

    public void E(List list) {
        this.n = list;
    }

    public void F(String str) {
        this.e = str;
    }

    public void G(cl0 cl0Var) {
        this.p = cl0Var;
    }

    public void H(Integer num) {
        this.k = num;
    }

    public void I(Integer num) {
        this.l = num;
    }

    public void J(int i) {
        this.m = i;
    }

    public void K(long j) {
        this.b = j;
    }

    public void L(boolean z) {
        this.h = z;
    }

    public void M(long j) {
        this.f = j;
    }

    public void N(String str) {
        this.i = str;
    }

    public void O(int[] iArr) {
        this.j = iArr;
    }

    public long a() {
        return this.d;
    }

    public ChatUser b() {
        return this.t;
    }

    public long c() {
        return this.c;
    }

    public EnrichMessageTag d() {
        return this.q;
    }

    public Bitmap e() {
        return this.r;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            cl0 cl0Var = (cl0) obj;
            if (this.a == cl0Var.a && this.b == cl0Var.b && this.c == cl0Var.c && this.s == cl0Var.s && this.d == cl0Var.d && this.f == cl0Var.f && this.g == cl0Var.g && this.h == cl0Var.h && this.m == cl0Var.m && Objects.equals(this.e, cl0Var.e) && Objects.equals(this.i, cl0Var.i) && Arrays.equals(this.j, cl0Var.j) && Objects.equals(this.k, cl0Var.k) && Objects.equals(this.l, cl0Var.l) && Objects.equals(this.n, cl0Var.n) && Objects.equals(this.o, cl0Var.o) && Objects.equals(this.p, cl0Var.p) && Objects.equals(this.q, cl0Var.q) && Objects.equals(this.t, cl0Var.t) && Objects.equals(this.r, cl0Var.r)) {
                return true;
            }
        }
        return false;
    }

    public List f() {
        return this.o;
    }

    public int g() {
        return this.g;
    }

    @Override // defpackage.n11
    public long getId() {
        return this.a;
    }

    public List h() {
        return this.n;
    }

    public int hashCode() {
        return (Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), Boolean.valueOf(this.s), Long.valueOf(this.d), this.e, Long.valueOf(this.f), Integer.valueOf(this.g), Boolean.valueOf(this.h), this.i, this.k, this.l, Integer.valueOf(this.m), this.n, this.o, this.p, this.q, this.r, this.t) * 31) + Arrays.hashCode(this.j);
    }

    public String i() {
        return this.e;
    }

    public cl0 j() {
        return this.p;
    }

    public Integer k() {
        return this.k;
    }

    public Integer l() {
        return this.l;
    }

    public int m() {
        return this.m;
    }

    public long n() {
        return this.b;
    }

    public long o() {
        return this.f;
    }

    public String p() {
        return this.i;
    }

    public int[] q() {
        return this.j;
    }

    public boolean r() {
        return !this.o.isEmpty();
    }

    public boolean s() {
        return !this.n.isEmpty();
    }

    public void t(boolean z) {
        this.s = z;
    }

    public boolean u() {
        return this.s;
    }

    public boolean v() {
        return this.h;
    }

    public void w(long j) {
        this.d = j;
    }

    public void x(ChatUser chatUser) {
        this.t = chatUser;
    }

    public void y(long j) {
        this.c = j;
    }

    public void z(EnrichMessageTag enrichMessageTag) {
        this.q = enrichMessageTag;
    }
}
