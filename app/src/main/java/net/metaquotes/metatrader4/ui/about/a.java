package net.metaquotes.metatrader4.ui.about;

import android.text.TextUtils;
import defpackage.b70;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.ci;
import defpackage.fc2;
import defpackage.k61;
import defpackage.l61;
import defpackage.lb3;
import defpackage.lo1;
import defpackage.lt2;
import defpackage.mo1;
import defpackage.n70;
import defpackage.nt2;
import defpackage.nw2;
import defpackage.p70;
import defpackage.qb3;
import defpackage.s80;
import defpackage.tg1;
import defpackage.tr0;
import defpackage.up2;
import defpackage.w90;
import defpackage.wp2;
import defpackage.zc1;
import defpackage.ze2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a extends lb3 {
    private p70 b;
    private final mo1 c;
    private final lt2 d;
    private final lo1 e;
    private final up2 f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: net.metaquotes.metatrader4.ui.about.a$a, reason: collision with other inner class name */
    public interface InterfaceC0138a {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: net.metaquotes.metatrader4.ui.about.a$a$a, reason: collision with other inner class name */
        public static final class C0139a implements InterfaceC0138a {
            private final Throwable a;

            public C0139a(Throwable th) {
                k61.e(th, "ex");
                this.a = th;
            }

            public final Throwable a() {
                return this.a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0139a) && k61.a(this.a, ((C0139a) obj).a);
            }

            public int hashCode() {
                return this.a.hashCode();
            }

            public String toString() {
                return "Error(ex=" + this.a + ")";
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: net.metaquotes.metatrader4.ui.about.a$a$b */
        public static final class b implements InterfaceC0138a {
            public static final b a = new b();

            private b() {
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 1741651787;
            }

            public String toString() {
                return "SentSuccess";
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements ze2 {
        final /* synthetic */ b b;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: net.metaquotes.metatrader4.ui.about.a$c$a, reason: collision with other inner class name */
        static final class C0140a extends nw2 implements bw0 {
            int n;
            final /* synthetic */ a o;
            final /* synthetic */ Exception p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0140a(a aVar, Exception exc, s80 s80Var) {
                super(2, s80Var);
                this.o = aVar;
                this.p = exc;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new C0140a(this.o, this.p, s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    lo1 lo1Var = this.o.e;
                    InterfaceC0138a.C0139a c0139a = new InterfaceC0138a.C0139a(this.p);
                    this.n = 1;
                    if (lo1Var.a(c0139a, this) == e) {
                        return e;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bf2.b(obj);
                }
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((C0140a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class b extends nw2 implements bw0 {
            int n;
            final /* synthetic */ a o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(a aVar, s80 s80Var) {
                super(2, s80Var);
                this.o = aVar;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new b(this.o, s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    lo1 lo1Var = this.o.e;
                    InterfaceC0138a.b bVar = InterfaceC0138a.b.a;
                    this.n = 1;
                    if (lo1Var.a(bVar, this) == e) {
                        return e;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bf2.b(obj);
                }
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        c(b bVar) {
            this.b = bVar;
        }

        @Override // defpackage.ze2
        public void b(Exception exc) {
            k61.e(exc, "ex");
            mo1 mo1Var = a.this.c;
            b bVar = this.b;
            mo1Var.setValue(b.b(bVar, null, null, null, null, null, false, a.this.l(bVar), 63, null));
            ci.b(qb3.a(a.this), null, null, new C0140a(a.this, exc, null), 3, null);
        }

        @Override // defpackage.ze2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r7) {
            ci.b(qb3.a(a.this), null, null, new b(a.this, null), 3, null);
        }
    }

    public a(p70 p70Var) {
        k61.e(p70Var, "contactDevUseCase");
        this.b = p70Var;
        mo1 a = nt2.a(new b());
        this.c = a;
        this.d = tr0.b(a);
        lo1 b2 = wp2.b(0, 0, null, 7, null);
        this.e = b2;
        this.f = tr0.a(b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l(b bVar) {
        if (bVar.e() == b70.SELECT_CATEGORY || TextUtils.isEmpty(bVar.h()) || TextUtils.isEmpty(bVar.g()) || TextUtils.isEmpty(bVar.i()) || TextUtils.isEmpty(bVar.f())) {
            return false;
        }
        return bVar.c();
    }

    public final up2 j() {
        return this.f;
    }

    public final lt2 k() {
        return this.d;
    }

    public final void m() {
        b bVar = (b) this.c.getValue();
        this.c.setValue(b.b(bVar, null, null, null, null, null, false, false, 63, null));
        c cVar = new c(bVar);
        b bVar2 = (b) this.c.getValue();
        n70 n70Var = new n70();
        n70Var.a = bVar2.h();
        n70Var.b = bVar2.g();
        n70Var.c = bVar2.e().e();
        n70Var.d = bVar2.i();
        n70Var.e = bVar2.f();
        this.b.c(new tg1(cVar), n70Var);
    }

    public final void n(boolean z) {
        b bVar = (b) this.c.getValue();
        b b2 = b.b(bVar, null, null, null, null, null, z, z, 31, null);
        if (k61.a(bVar, b2)) {
            return;
        }
        this.c.setValue(b.b(b2, null, null, null, null, null, false, l(b2), 63, null));
    }

    public final void o(b70 b70Var) {
        k61.e(b70Var, "value");
        b bVar = (b) this.c.getValue();
        b b2 = b.b(bVar, null, null, b70Var, null, null, false, false, fc2.L0, null);
        if (k61.a(bVar, b2)) {
            return;
        }
        this.c.setValue(b.b(b2, null, null, null, null, null, false, l(b2), 63, null));
    }

    public final void p(String str) {
        k61.e(str, "value");
        b bVar = (b) this.c.getValue();
        b b2 = b.b(bVar, null, null, null, null, str, false, false, 111, null);
        if (k61.a(bVar, b2)) {
            return;
        }
        this.c.setValue(b.b(b2, null, null, null, null, null, false, l(b2), 63, null));
    }

    public final void q(String str) {
        k61.e(str, "value");
        b bVar = (b) this.c.getValue();
        b b2 = b.b(bVar, null, str, null, null, null, false, false, fc2.N0, null);
        if (k61.a(bVar, b2)) {
            return;
        }
        this.c.setValue(b.b(b2, null, null, null, null, null, false, l(b2), 63, null));
    }

    public final void r(String str) {
        k61.e(str, "value");
        b bVar = (b) this.c.getValue();
        b b2 = b.b(bVar, str, null, null, null, null, false, false, fc2.O0, null);
        if (k61.a(bVar, b2)) {
            return;
        }
        this.c.setValue(b.b(b2, null, null, null, null, null, false, l(b2), 63, null));
    }

    public final void s(String str) {
        k61.e(str, "value");
        b bVar = (b) this.c.getValue();
        b b2 = b.b(bVar, null, null, null, str, null, false, false, 119, null);
        if (k61.a(bVar, b2)) {
            return;
        }
        this.c.setValue(b.b(b2, null, null, null, null, null, false, l(b2), 63, null));
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        private final String a;
        private final String b;
        private final b70 c;
        private final String d;
        private final String e;
        private final boolean f;
        private final boolean g;

        public b(String str, String str2, b70 b70Var, String str3, String str4, boolean z, boolean z2) {
            k61.e(str, "name");
            k61.e(str2, "email");
            k61.e(b70Var, "category");
            k61.e(str3, "title");
            k61.e(str4, "description");
            this.a = str;
            this.b = str2;
            this.c = b70Var;
            this.d = str3;
            this.e = str4;
            this.f = z;
            this.g = z2;
        }

        public static /* synthetic */ b b(b bVar, String str, String str2, b70 b70Var, String str3, String str4, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.a;
            }
            if ((i & 2) != 0) {
                str2 = bVar.b;
            }
            if ((i & 4) != 0) {
                b70Var = bVar.c;
            }
            if ((i & 8) != 0) {
                str3 = bVar.d;
            }
            if ((i & 16) != 0) {
                str4 = bVar.e;
            }
            if ((i & 32) != 0) {
                z = bVar.f;
            }
            if ((i & 64) != 0) {
                z2 = bVar.g;
            }
            boolean z3 = z;
            boolean z4 = z2;
            String str5 = str4;
            b70 b70Var2 = b70Var;
            return bVar.a(str, str2, b70Var2, str3, str5, z3, z4);
        }

        public final b a(String str, String str2, b70 b70Var, String str3, String str4, boolean z, boolean z2) {
            k61.e(str, "name");
            k61.e(str2, "email");
            k61.e(b70Var, "category");
            k61.e(str3, "title");
            k61.e(str4, "description");
            return new b(str, str2, b70Var, str3, str4, z, z2);
        }

        public final boolean c() {
            return this.f;
        }

        public final boolean d() {
            return this.g;
        }

        public final b70 e() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return k61.a(this.a, bVar.a) && k61.a(this.b, bVar.b) && this.c == bVar.c && k61.a(this.d, bVar.d) && k61.a(this.e, bVar.e) && this.f == bVar.f && this.g == bVar.g;
        }

        public final String f() {
            return this.e;
        }

        public final String g() {
            return this.b;
        }

        public final String h() {
            return this.a;
        }

        public int hashCode() {
            return (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + zc1.a(this.f)) * 31) + zc1.a(this.g);
        }

        public final String i() {
            return this.d;
        }

        public String toString() {
            return "State(name=" + this.a + ", email=" + this.b + ", category=" + this.c + ", title=" + this.d + ", description=" + this.e + ", agreementAccepted=" + this.f + ", canSend=" + this.g + ")";
        }

        public b() {
            this("", "", b70.SELECT_CATEGORY, "", "", false, false);
        }
    }
}
