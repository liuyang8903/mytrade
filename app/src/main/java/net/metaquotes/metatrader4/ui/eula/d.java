package net.metaquotes.metatrader4.ui.eula;

import defpackage.ae0;
import defpackage.bo0;
import defpackage.ej0;
import defpackage.g52;
import defpackage.ii1;
import defpackage.j10;
import defpackage.ji1;
import defpackage.l80;
import defpackage.mk2;
import defpackage.n1;
import defpackage.n70;
import defpackage.oh;
import defpackage.oh2;
import defpackage.qh2;
import defpackage.qu2;
import defpackage.re2;
import defpackage.t21;
import defpackage.te2;
import defpackage.tx2;
import defpackage.ug0;
import defpackage.v11;
import defpackage.w11;
import defpackage.yi2;
import defpackage.yx2;
import defpackage.zg2;
import defpackage.zr0;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.ServerRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class d extends tx2 {
    private final ji1 n;
    private final oh2 o;
    private final ii1 p;
    private final re2 q;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: net.metaquotes.metatrader4.ui.eula.d$a$a, reason: collision with other inner class name */
        public static final class C0158a implements a {
            private final List a;
            private final String b;

            public C0158a(List list, String str) {
                v11.e(list, "servers");
                v11.e(str, "company");
                this.a = list;
                this.b = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0158a)) {
                    return false;
                }
                C0158a c0158a = (C0158a) obj;
                return v11.a(this.a, c0158a.a) && v11.a(this.b, c0158a.b);
            }

            public int hashCode() {
                return (this.a.hashCode() * 31) + this.b.hashCode();
            }

            public String toString() {
                return "OpenAccount(servers=" + this.a + ", company=" + this.b + ")";
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class b implements a {
            public static final b a = new b();

            private b() {
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -1540544541;
            }

            public String toString() {
                return "SkipAllocation";
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        int q;

        b(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((b) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return d.this.new b(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                Settings.m("Registration.FirstRun", false);
                ii1 ii1Var = d.this.p;
                a.b bVar = a.b.a;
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends mk2 implements zr0 {
        int q;

        c(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((c) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return d.this.new c(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            if (this.q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g52.b(obj);
            ServerRecord u = d.this.u();
            if (u == null) {
                return qu2.a;
            }
            d.this.n.setValue(u);
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: net.metaquotes.metatrader4.ui.eula.d$d, reason: collision with other inner class name */
    static final class C0159d extends mk2 implements zr0 {
        Object q;
        int r;

        C0159d(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((C0159d) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return d.this.new C0159d(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.r;
            if (i == 0) {
                g52.b(obj);
                ServerRecord serverRecord = (ServerRecord) d.this.t().getValue();
                if (serverRecord == null) {
                    return qu2.a;
                }
                d dVar = d.this;
                this.q = zg2.a(serverRecord);
                this.r = 1;
                if (dVar.y(serverRecord, this) == c) {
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

    public d() {
        ji1 a2 = qh2.a(null);
        this.n = a2;
        this.o = bo0.b(a2);
        ii1 b2 = te2.b(0, 0, null, 7, null);
        this.p = b2;
        this.q = bo0.a(b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ServerRecord u() {
        ServerRecord serverRecord;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return null;
        }
        String brokerServerName = FintezaConnect.getBrokerServerName();
        if (r0.getServerHash(brokerServerName) != null) {
            ServerRecord serversGet = r0.serversGet(brokerServerName);
            if (serversGet != null) {
                return serversGet;
            }
        } else {
            ArrayList A = n1.A();
            v11.d(A, "getPriorityServers(...)");
            if (!A.isEmpty() && (serverRecord = (ServerRecord) A.get(0)) != null) {
                return serverRecord;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object y(ServerRecord serverRecord, n70 n70Var) {
        new ug0().c(ej0.p);
        String str = serverRecord.n;
        if (!n1.w().C(serverRecord)) {
            Object a2 = this.p.a(a.b.a, n70Var);
            return a2 == w11.c() ? a2 : qu2.a;
        }
        ii1 ii1Var = this.p;
        List d = j10.d(serverRecord);
        v11.b(str);
        Object a3 = ii1Var.a(new a.C0158a(d, str), n70Var);
        return a3 == w11.c() ? a3 : qu2.a;
    }

    public final t21 r() {
        t21 b2;
        b2 = oh.b(yx2.a(this), null, null, new b(null), 3, null);
        return b2;
    }

    public final re2 s() {
        return this.q;
    }

    public final oh2 t() {
        return this.o;
    }

    public final String v() {
        ServerRecord serverRecord = (ServerRecord) this.o.getValue();
        String str = serverRecord != null ? serverRecord.s : null;
        if (str == null || str.length() == 0) {
            return null;
        }
        if (yi2.B(str, "http:", false, 2, null)) {
            return yi2.x(str, "http:", "https:", false, 4, null);
        }
        if (yi2.B(str, "https:", false, 2, null)) {
            return str;
        }
        return "https://" + str;
    }

    public final t21 w() {
        t21 b2;
        b2 = oh.b(yx2.a(this), ae0.b(), null, new c(null), 2, null);
        return b2;
    }

    public final t21 x() {
        t21 b2;
        b2 = oh.b(yx2.a(this), null, null, new C0159d(null), 3, null);
        return b2;
    }
}
