package net.metaquotes.metatrader4.ui.eula;

import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.ci;
import defpackage.dg0;
import defpackage.g1;
import defpackage.hs2;
import defpackage.j20;
import defpackage.k61;
import defpackage.l61;
import defpackage.lb3;
import defpackage.lo1;
import defpackage.lt2;
import defpackage.mo1;
import defpackage.nt2;
import defpackage.nw2;
import defpackage.p71;
import defpackage.qb3;
import defpackage.rl0;
import defpackage.s80;
import defpackage.tr0;
import defpackage.up2;
import defpackage.vu2;
import defpackage.w90;
import defpackage.wp2;
import defpackage.zi0;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.ServerRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class d extends lb3 {
    private final mo1 b;
    private final lt2 c;
    private final lo1 d;
    private final up2 e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: net.metaquotes.metatrader4.ui.eula.d$a$a, reason: collision with other inner class name */
        public static final class C0149a implements a {
            private final List a;
            private final String b;

            public C0149a(List list, String str) {
                k61.e(list, "servers");
                k61.e(str, "company");
                this.a = list;
                this.b = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0149a)) {
                    return false;
                }
                C0149a c0149a = (C0149a) obj;
                return k61.a(this.a, c0149a.a) && k61.a(this.b, c0149a.b);
            }

            public int hashCode() {
                return (this.a.hashCode() * 31) + this.b.hashCode();
            }

            public String toString() {
                return "OpenAccount(servers=" + this.a + ", company=" + this.b + ")";
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;

        b(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return d.this.new b(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                Settings.m("Registration.FirstRun", false);
                lo1 lo1Var = d.this.d;
                a.b bVar = a.b.a;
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements bw0 {
        int n;

        c(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return d.this.new c(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            ServerRecord n = d.this.n();
            if (n == null) {
                return b83.a;
            }
            d.this.b.setValue(n);
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((c) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: net.metaquotes.metatrader4.ui.eula.d$d, reason: collision with other inner class name */
    static final class C0150d extends nw2 implements bw0 {
        Object n;
        int o;

        C0150d(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return d.this.new C0150d(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.o;
            if (i == 0) {
                bf2.b(obj);
                ServerRecord serverRecord = (ServerRecord) d.this.m().getValue();
                if (serverRecord == null) {
                    return b83.a;
                }
                d dVar = d.this;
                this.n = hs2.a(serverRecord);
                this.o = 1;
                if (dVar.r(serverRecord, this) == e) {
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
            return ((C0150d) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public d() {
        mo1 a2 = nt2.a(null);
        this.b = a2;
        this.c = tr0.b(a2);
        lo1 b2 = wp2.b(0, 0, null, 7, null);
        this.d = b2;
        this.e = tr0.a(b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ServerRecord n() {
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
            ArrayList A = g1.A();
            k61.d(A, "getPriorityServers(...)");
            if (!A.isEmpty() && (serverRecord = (ServerRecord) A.get(0)) != null) {
                return serverRecord;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object r(ServerRecord serverRecord, s80 s80Var) {
        new zi0().c(rl0.p);
        String str = serverRecord.n;
        if (!g1.w().C(serverRecord)) {
            Object a2 = this.d.a(a.b.a, s80Var);
            return a2 == l61.e() ? a2 : b83.a;
        }
        lo1 lo1Var = this.d;
        List d = j20.d(serverRecord);
        k61.b(str);
        Object a3 = lo1Var.a(new a.C0149a(d, str), s80Var);
        return a3 == l61.e() ? a3 : b83.a;
    }

    public final p71 k() {
        p71 b2;
        b2 = ci.b(qb3.a(this), null, null, new b(null), 3, null);
        return b2;
    }

    public final up2 l() {
        return this.e;
    }

    public final lt2 m() {
        return this.c;
    }

    public final String o() {
        ServerRecord serverRecord = (ServerRecord) this.c.getValue();
        String str = serverRecord != null ? serverRecord.s : null;
        if (str == null || str.length() == 0) {
            return null;
        }
        if (vu2.H(str, "http:", false, 2, null)) {
            return vu2.D(str, "http:", "https:", false, 4, null);
        }
        if (vu2.H(str, "https:", false, 2, null)) {
            return str;
        }
        return "https://" + str;
    }

    public final p71 p() {
        p71 b2;
        b2 = ci.b(qb3.a(this), dg0.b(), null, new c(null), 2, null);
        return b2;
    }

    public final p71 q() {
        p71 b2;
        b2 = ci.b(qb3.a(this), null, null, new C0150d(null), 3, null);
        return b2;
    }
}
