package net.metaquotes.metatrader4.ui.about;

import android.text.TextUtils;
import defpackage.bo0;
import defpackage.e52;
import defpackage.g52;
import defpackage.g60;
import defpackage.i60;
import defpackage.ii1;
import defpackage.ji1;
import defpackage.l80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.oh;
import defpackage.oh2;
import defpackage.qh2;
import defpackage.qu2;
import defpackage.rb1;
import defpackage.re2;
import defpackage.te2;
import defpackage.tx2;
import defpackage.u50;
import defpackage.v11;
import defpackage.v22;
import defpackage.w11;
import defpackage.w71;
import defpackage.yx2;
import defpackage.zr0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a extends tx2 {
    private i60 n;
    private final ji1 o;
    private final oh2 p;
    private final ii1 q;
    private final re2 r;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: net.metaquotes.metatrader4.ui.about.a$a, reason: collision with other inner class name */
    public interface InterfaceC0149a {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: net.metaquotes.metatrader4.ui.about.a$a$a, reason: collision with other inner class name */
        public static final class C0150a implements InterfaceC0149a {
            private final Throwable a;

            public C0150a(Throwable th) {
                v11.e(th, "ex");
                this.a = th;
            }

            public final Throwable a() {
                return this.a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0150a) && v11.a(this.a, ((C0150a) obj).a);
            }

            public int hashCode() {
                return this.a.hashCode();
            }

            public String toString() {
                return "Error(ex=" + this.a + ")";
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: net.metaquotes.metatrader4.ui.about.a$a$b */
        public static final class b implements InterfaceC0149a {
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c implements e52 {
        final /* synthetic */ b b;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: net.metaquotes.metatrader4.ui.about.a$c$a, reason: collision with other inner class name */
        static final class C0151a extends mk2 implements zr0 {
            int q;
            final /* synthetic */ a r;
            final /* synthetic */ Exception s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0151a(a aVar, Exception exc, n70 n70Var) {
                super(2, n70Var);
                this.r = aVar;
                this.s = exc;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((C0151a) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                return new C0151a(this.r, this.s, n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                Object c = w11.c();
                int i = this.q;
                if (i == 0) {
                    g52.b(obj);
                    ii1 ii1Var = this.r.q;
                    InterfaceC0149a.C0150a c0150a = new InterfaceC0149a.C0150a(this.s);
                    this.q = 1;
                    if (ii1Var.a(c0150a, this) == c) {
                        return c;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g52.b(obj);
                }
                return qu2.a;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class b extends mk2 implements zr0 {
            int q;
            final /* synthetic */ a r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(a aVar, n70 n70Var) {
                super(2, n70Var);
                this.r = aVar;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((b) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                return new b(this.r, n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                Object c = w11.c();
                int i = this.q;
                if (i == 0) {
                    g52.b(obj);
                    ii1 ii1Var = this.r.q;
                    InterfaceC0149a.b bVar = InterfaceC0149a.b.a;
                    this.q = 1;
                    if (ii1Var.a(bVar, this) == c) {
                        return c;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g52.b(obj);
                }
                return qu2.a;
            }
        }

        c(b bVar) {
            this.b = bVar;
        }

        @Override // defpackage.e52
        public void b(Exception exc) {
            v11.e(exc, "ex");
            ji1 ji1Var = a.this.o;
            b bVar = this.b;
            ji1Var.setValue(b.b(bVar, null, null, null, null, null, false, a.this.s(bVar), 63, null));
            oh.b(yx2.a(a.this), null, null, new C0151a(a.this, exc, null), 3, null);
        }

        @Override // defpackage.e52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r7) {
            oh.b(yx2.a(a.this), null, null, new b(a.this, null), 3, null);
        }
    }

    public a(i60 i60Var) {
        v11.e(i60Var, "contactDevUseCase");
        this.n = i60Var;
        ji1 a = qh2.a(new b());
        this.o = a;
        this.p = bo0.b(a);
        ii1 b2 = te2.b(0, 0, null, 7, null);
        this.q = b2;
        this.r = bo0.a(b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s(b bVar) {
        if (bVar.e() == u50.SELECT_CATEGORY || TextUtils.isEmpty(bVar.h()) || TextUtils.isEmpty(bVar.g()) || TextUtils.isEmpty(bVar.i()) || TextUtils.isEmpty(bVar.f())) {
            return false;
        }
        return bVar.c();
    }

    public final re2 q() {
        return this.r;
    }

    public final oh2 r() {
        return this.p;
    }

    public final void t() {
        b bVar = (b) this.o.getValue();
        this.o.setValue(b.b(bVar, null, null, null, null, null, false, false, 63, null));
        c cVar = new c(bVar);
        b bVar2 = (b) this.o.getValue();
        g60 g60Var = new g60();
        g60Var.a = bVar2.h();
        g60Var.b = bVar2.g();
        g60Var.c = bVar2.e().b();
        g60Var.d = bVar2.i();
        g60Var.e = bVar2.f();
        this.n.c(new rb1(cVar), g60Var);
    }

    public final void u(boolean z) {
        b bVar = (b) this.o.getValue();
        b b2 = b.b(bVar, null, null, null, null, null, z, z, 31, null);
        if (v11.a(bVar, b2)) {
            return;
        }
        this.o.setValue(b.b(b2, null, null, null, null, null, false, s(b2), 63, null));
    }

    public final void v(u50 u50Var) {
        v11.e(u50Var, "value");
        b bVar = (b) this.o.getValue();
        b b2 = b.b(bVar, null, null, u50Var, null, null, false, false, v22.L0, null);
        if (v11.a(bVar, b2)) {
            return;
        }
        this.o.setValue(b.b(b2, null, null, null, null, null, false, s(b2), 63, null));
    }

    public final void w(String str) {
        v11.e(str, "value");
        b bVar = (b) this.o.getValue();
        b b2 = b.b(bVar, null, null, null, null, str, false, false, 111, null);
        if (v11.a(bVar, b2)) {
            return;
        }
        this.o.setValue(b.b(b2, null, null, null, null, null, false, s(b2), 63, null));
    }

    public final void x(String str) {
        v11.e(str, "value");
        b bVar = (b) this.o.getValue();
        b b2 = b.b(bVar, null, str, null, null, null, false, false, v22.N0, null);
        if (v11.a(bVar, b2)) {
            return;
        }
        this.o.setValue(b.b(b2, null, null, null, null, null, false, s(b2), 63, null));
    }

    public final void y(String str) {
        v11.e(str, "value");
        b bVar = (b) this.o.getValue();
        b b2 = b.b(bVar, str, null, null, null, null, false, false, v22.O0, null);
        if (v11.a(bVar, b2)) {
            return;
        }
        this.o.setValue(b.b(b2, null, null, null, null, null, false, s(b2), 63, null));
    }

    public final void z(String str) {
        v11.e(str, "value");
        b bVar = (b) this.o.getValue();
        b b2 = b.b(bVar, null, null, null, str, null, false, false, v22.H0, null);
        if (v11.a(bVar, b2)) {
            return;
        }
        this.o.setValue(b.b(b2, null, null, null, null, null, false, s(b2), 63, null));
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        private final String a;
        private final String b;
        private final u50 c;
        private final String d;
        private final String e;
        private final boolean f;
        private final boolean g;

        public b(String str, String str2, u50 u50Var, String str3, String str4, boolean z, boolean z2) {
            v11.e(str, "name");
            v11.e(str2, "email");
            v11.e(u50Var, "category");
            v11.e(str3, "title");
            v11.e(str4, "description");
            this.a = str;
            this.b = str2;
            this.c = u50Var;
            this.d = str3;
            this.e = str4;
            this.f = z;
            this.g = z2;
        }

        public static /* synthetic */ b b(b bVar, String str, String str2, u50 u50Var, String str3, String str4, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.a;
            }
            if ((i & 2) != 0) {
                str2 = bVar.b;
            }
            if ((i & 4) != 0) {
                u50Var = bVar.c;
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
            u50 u50Var2 = u50Var;
            return bVar.a(str, str2, u50Var2, str3, str5, z3, z4);
        }

        public final b a(String str, String str2, u50 u50Var, String str3, String str4, boolean z, boolean z2) {
            v11.e(str, "name");
            v11.e(str2, "email");
            v11.e(u50Var, "category");
            v11.e(str3, "title");
            v11.e(str4, "description");
            return new b(str, str2, u50Var, str3, str4, z, z2);
        }

        public final boolean c() {
            return this.f;
        }

        public final boolean d() {
            return this.g;
        }

        public final u50 e() {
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
            return v11.a(this.a, bVar.a) && v11.a(this.b, bVar.b) && this.c == bVar.c && v11.a(this.d, bVar.d) && v11.a(this.e, bVar.e) && this.f == bVar.f && this.g == bVar.g;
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
            return (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + w71.a(this.f)) * 31) + w71.a(this.g);
        }

        public final String i() {
            return this.d;
        }

        public String toString() {
            return "State(name=" + this.a + ", email=" + this.b + ", category=" + this.c + ", title=" + this.d + ", description=" + this.e + ", agreementAccepted=" + this.f + ", canSend=" + this.g + ")";
        }

        public b() {
            this("", "", u50.SELECT_CATEGORY, "", "", false, false);
        }
    }
}
