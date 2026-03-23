package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import defpackage.fm1;
import defpackage.ij1;
import defpackage.jl1;
import defpackage.sk1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ij1 {
    public static final a j = new a(null);
    private static boolean k = true;
    private final Context a;
    private final xj1 b;
    private final bj1 c;
    private Activity d;
    private il1 e;
    private boolean f;
    private final bq1 g;
    private boolean h;
    private final t51 i;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class b extends im1 {
        private final fm1 g;
        final /* synthetic */ ij1 h;

        public b(ij1 ij1Var, fm1 fm1Var) {
            v11.e(fm1Var, "navigator");
            this.h = ij1Var;
            this.g = fm1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final qu2 s(b bVar, ui1 ui1Var) {
            super.f(ui1Var);
            return qu2.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final qu2 t(b bVar, ui1 ui1Var, boolean z) {
            super.i(ui1Var, z);
            return qu2.a;
        }

        @Override // defpackage.im1
        public ui1 b(sk1 sk1Var, Bundle bundle) {
            v11.e(sk1Var, "destination");
            return this.h.b.s(sk1Var, bundle);
        }

        @Override // defpackage.im1
        public void f(final ui1 ui1Var) {
            v11.e(ui1Var, "entry");
            this.h.b.Z(this, ui1Var, new jr0() { // from class: jj1
                @Override // defpackage.jr0
                public final Object b() {
                    qu2 s;
                    s = ij1.b.s(ij1.b.this, ui1Var);
                    return s;
                }
            });
        }

        @Override // defpackage.im1
        public void i(final ui1 ui1Var, final boolean z) {
            v11.e(ui1Var, "popUpTo");
            this.h.b.h0(this, ui1Var, z, new jr0() { // from class: kj1
                @Override // defpackage.jr0
                public final Object b() {
                    qu2 t;
                    t = ij1.b.t(ij1.b.this, ui1Var, z);
                    return t;
                }
            });
        }

        @Override // defpackage.im1
        public void j(ui1 ui1Var, boolean z) {
            v11.e(ui1Var, "popUpTo");
            super.j(ui1Var, z);
        }

        @Override // defpackage.im1
        public void k(ui1 ui1Var) {
            v11.e(ui1Var, "entry");
            super.k(ui1Var);
            this.h.b.v0(ui1Var);
        }

        @Override // defpackage.im1
        public void l(ui1 ui1Var) {
            v11.e(ui1Var, "backStackEntry");
            this.h.b.w0(this, ui1Var);
        }

        public final void q(ui1 ui1Var) {
            v11.e(ui1Var, "backStackEntry");
            super.l(ui1Var);
        }

        public final fm1 r() {
            return this.g;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface c {
        void a(ij1 ij1Var, sk1 sk1Var, Bundle bundle);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class d extends bq1 {
        d() {
            super(false);
        }

        @Override // defpackage.bq1
        public void d() {
            ij1.this.Q();
        }
    }

    public ij1(Context context) {
        Object obj;
        v11.e(context, "context");
        this.a = context;
        this.b = new xj1(this, new jr0() { // from class: cj1
            @Override // defpackage.jr0
            public final Object b() {
                qu2 H;
                H = ij1.H(ij1.this);
                return H;
            }
        });
        this.c = new bj1(context);
        Iterator it = wb2.d(context, new lr0() { // from class: dj1
            @Override // defpackage.lr0
            public final Object g(Object obj2) {
                Context h;
                h = ij1.h((Context) obj2);
                return h;
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            }
        }
        this.d = (Activity) obj;
        this.g = new d();
        this.h = true;
        this.b.T().b(new dl1(this.b.T()));
        this.b.T().b(new e3(this.a));
        this.i = w51.a(new jr0() { // from class: ej1
            @Override // defpackage.jr0
            public final Object b() {
                il1 I;
                I = ij1.I(ij1.this);
                return I;
            }
        });
    }

    private final boolean D(int[] iArr, Bundle[] bundleArr, boolean z) {
        sk1 K;
        zk1 zk1Var;
        int i = 0;
        if (z) {
            if (!this.b.I().isEmpty()) {
                zk1 S = this.b.S();
                v11.b(S);
                V(this, S.s(), true, false, 4, null);
            }
            while (i < iArr.length) {
                int i2 = iArr[i];
                int i3 = i + 1;
                Bundle bundle = bundleArr[i];
                final sk1 o = o(this, i2, null, 2, null);
                if (o == null) {
                    throw new IllegalStateException("Deep Linking failed: destination " + sk1.r.d(this.c, i2) + " cannot be found from the current destination " + v());
                }
                O(o, bundle, ll1.a(new lr0() { // from class: fj1
                    @Override // defpackage.lr0
                    public final Object g(Object obj) {
                        qu2 E;
                        E = ij1.E(sk1.this, this, (kl1) obj);
                        return E;
                    }
                }), null);
                i = i3;
            }
            this.f = true;
            return true;
        }
        zk1 S2 = this.b.S();
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            Bundle bundle2 = bundleArr[i4];
            if (i4 == 0) {
                K = this.b.S();
            } else {
                v11.b(S2);
                K = S2.K(i5);
            }
            if (K == null) {
                throw new IllegalStateException("Deep Linking failed: destination " + sk1.r.d(this.c, i5) + " cannot be found in graph " + S2);
            }
            if (i4 == iArr.length - 1) {
                jl1.a aVar = new jl1.a();
                zk1 S3 = this.b.S();
                v11.b(S3);
                O(K, bundle2, jl1.a.l(aVar, S3.s(), true, false, 4, null).b(0).c(0).a(), null);
            } else if (K instanceof zk1) {
                while (true) {
                    zk1Var = (zk1) K;
                    v11.b(zk1Var);
                    if (!(zk1Var.K(zk1Var.R()) instanceof zk1)) {
                        break;
                    }
                    K = zk1Var.K(zk1Var.R());
                }
                S2 = zk1Var;
            }
        }
        this.f = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 E(sk1 sk1Var, ij1 ij1Var, kl1 kl1Var) {
        v11.e(kl1Var, "$this$navOptions");
        kl1Var.a(new lr0() { // from class: gj1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                qu2 F;
                F = ij1.F((e5) obj);
                return F;
            }
        });
        if (sk1Var instanceof zk1) {
            Iterator it = sk1.r.e(sk1Var).iterator();
            while (true) {
                if (it.hasNext()) {
                    sk1 sk1Var2 = (sk1) it.next();
                    sk1 v = ij1Var.v();
                    if (v11.a(sk1Var2, v != null ? v.v() : null)) {
                        break;
                    }
                } else if (k) {
                    kl1Var.c(zk1.u.d(ij1Var.x()).s(), new lr0() { // from class: hj1
                        @Override // defpackage.lr0
                        public final Object g(Object obj) {
                            qu2 G;
                            G = ij1.G((iv1) obj);
                            return G;
                        }
                    });
                }
            }
        }
        return qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 F(e5 e5Var) {
        v11.e(e5Var, "$this$anim");
        e5Var.e(0);
        e5Var.f(0);
        return qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 G(iv1 iv1Var) {
        v11.e(iv1Var, "$this$popUpTo");
        iv1Var.c(true);
        return qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 H(ij1 ij1Var) {
        ij1Var.h0();
        return qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final il1 I(ij1 ij1Var) {
        il1 il1Var = ij1Var.e;
        return il1Var == null ? new il1(ij1Var.a, ij1Var.b.T()) : il1Var;
    }

    private final void O(sk1 sk1Var, Bundle bundle, jl1 jl1Var, fm1.a aVar) {
        this.b.d0(sk1Var, bundle, jl1Var, aVar);
    }

    public static /* synthetic */ boolean T(ij1 ij1Var, String str, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return ij1Var.S(str, z, z2);
    }

    private final boolean U(int i, boolean z, boolean z2) {
        return this.b.o0(i, z, z2);
    }

    static /* synthetic */ boolean V(ij1 ij1Var, int i, boolean z, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        return ij1Var.U(i, z, z2);
    }

    private final boolean f0() {
        it1[] it1VarArr;
        int i = 0;
        if (!this.f) {
            return false;
        }
        Activity activity = this.d;
        v11.b(activity);
        Intent intent = activity.getIntent();
        Bundle extras = intent.getExtras();
        v11.b(extras);
        int[] intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
        v11.b(intArray);
        List b0 = i8.b0(intArray);
        ArrayList parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
        if (b0.size() < 2) {
            return false;
        }
        int intValue = ((Number) j10.A(b0)).intValue();
        if (parcelableArrayList != null) {
        }
        sk1 q = q(this, x(), intValue, false, null, 4, null);
        if (q instanceof zk1) {
            intValue = zk1.u.d((zk1) q).s();
        }
        sk1 v = v();
        if (v == null || intValue != v.s()) {
            return false;
        }
        pk1 l = l();
        Map h = dc1.h();
        if (h.isEmpty()) {
            it1VarArr = new it1[0];
        } else {
            ArrayList arrayList = new ArrayList(h.size());
            for (Map.Entry entry : h.entrySet()) {
                arrayList.add(ms2.a((String) entry.getKey(), entry.getValue()));
            }
            it1VarArr = (it1[]) arrayList.toArray(new it1[0]);
        }
        Bundle a2 = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
        Bundle a3 = w82.a(a2);
        v11.b(intent);
        w82.l(a3, "android-support-nav:controller:deepLinkIntent", intent);
        Bundle bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
        if (bundle != null) {
            w82.b(a3, bundle);
        }
        l.i(a2);
        for (Object obj : b0) {
            int i2 = i + 1;
            if (i < 0) {
                j10.p();
            }
            l.e(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i) : null);
            i = i2;
        }
        l.f().o();
        Activity activity2 = this.d;
        if (activity2 == null) {
            return true;
        }
        activity2.finish();
        return true;
    }

    private final boolean g0() {
        it1[] it1VarArr;
        Bundle i;
        sk1 v = v();
        v11.b(v);
        int s = v.s();
        for (zk1 v2 = v.v(); v2 != null; v2 = v2.v()) {
            if (v2.R() != s) {
                Map h = dc1.h();
                if (h.isEmpty()) {
                    it1VarArr = new it1[0];
                } else {
                    ArrayList arrayList = new ArrayList(h.size());
                    for (Map.Entry entry : h.entrySet()) {
                        arrayList.add(ms2.a((String) entry.getKey(), entry.getValue()));
                    }
                    it1VarArr = (it1[]) arrayList.toArray(new it1[0]);
                }
                Bundle a2 = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
                Bundle a3 = w82.a(a2);
                Activity activity = this.d;
                if (activity != null) {
                    v11.b(activity);
                    if (activity.getIntent() != null) {
                        Activity activity2 = this.d;
                        v11.b(activity2);
                        if (activity2.getIntent().getData() != null) {
                            Activity activity3 = this.d;
                            v11.b(activity3);
                            Intent intent = activity3.getIntent();
                            v11.d(intent, "getIntent(...)");
                            w82.l(a3, "android-support-nav:controller:deepLinkIntent", intent);
                            zk1 Q = this.b.Q();
                            Activity activity4 = this.d;
                            v11.b(activity4);
                            Intent intent2 = activity4.getIntent();
                            v11.d(intent2, "getIntent(...)");
                            sk1.b U = Q.U(yj1.a(intent2), true, true, Q);
                            if ((U != null ? U.c() : null) != null && (i = U.b().i(U.c())) != null) {
                                w82.b(a3, i);
                            }
                        }
                    }
                }
                pk1.k(new pk1(this), v2.s(), null, 2, null).i(a2).f().o();
                Activity activity5 = this.d;
                if (activity5 != null) {
                    activity5.finish();
                }
                return true;
            }
            s = v2.s();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context h(Context context) {
        v11.e(context, "it");
        if (context instanceof ContextWrapper) {
            return ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000b, code lost:
    
        if (w() > 1) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void h0() {
        /*
            r3 = this;
            bq1 r0 = r3.g
            boolean r1 = r3.h
            if (r1 == 0) goto Le
            int r1 = r3.w()
            r2 = 1
            if (r1 <= r2) goto Le
            goto Lf
        Le:
            r2 = 0
        Lf:
            r0.j(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij1.h0():void");
    }

    public static /* synthetic */ sk1 o(ij1 ij1Var, int i, sk1 sk1Var, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestination");
        }
        if ((i2 & 2) != 0) {
            sk1Var = null;
        }
        return ij1Var.n(i, sk1Var);
    }

    public static /* synthetic */ sk1 q(ij1 ij1Var, sk1 sk1Var, int i, boolean z, sk1 sk1Var2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestinationComprehensive");
        }
        if ((i2 & 4) != 0) {
            sk1Var2 = null;
        }
        return ij1Var.p(sk1Var, i, z, sk1Var2);
    }

    private final String r(int[] iArr) {
        return this.b.G(iArr);
    }

    private final int w() {
        y7 I = this.b.I();
        int i = 0;
        if (cq1.a(I) && I.isEmpty()) {
            return 0;
        }
        Iterator<E> it = I.iterator();
        while (it.hasNext()) {
            if (!(((ui1) it.next()).e() instanceof zk1) && (i = i + 1) < 0) {
                j10.o();
            }
        }
        return i;
    }

    public hm1 A() {
        return this.b.P();
    }

    public final oh2 B() {
        return this.b.R();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean C(android.content.Intent r13) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij1.C(android.content.Intent):boolean");
    }

    public void J(int i) {
        K(i, null);
    }

    public void K(int i, Bundle bundle) {
        L(i, bundle, null);
    }

    public void L(int i, Bundle bundle, jl1 jl1Var) {
        M(i, bundle, jl1Var, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M(int r11, android.os.Bundle r12, defpackage.jl1 r13, fm1.a r14) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij1.M(int, android.os.Bundle, jl1, fm1$a):void");
    }

    public void N(qk1 qk1Var, jl1 jl1Var) {
        v11.e(qk1Var, "request");
        this.b.b0(qk1Var, jl1Var);
    }

    public boolean P() {
        Intent intent;
        if (w() != 1) {
            return Q();
        }
        Activity activity = this.d;
        Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
        return (extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null) != null ? f0() : g0();
    }

    public boolean Q() {
        return this.b.i0();
    }

    public boolean R(int i, boolean z) {
        return this.b.j0(i, z);
    }

    public final boolean S(String str, boolean z, boolean z2) {
        v11.e(str, "route");
        return this.b.l0(str, z, z2);
    }

    public void W(c cVar) {
        v11.e(cVar, "listener");
        this.b.x0(cVar);
    }

    public void X(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(this.a.getClassLoader());
        }
        this.b.y0(bundle);
        if (bundle != null) {
            Boolean g = l82.g(l82.a(bundle), "android-support-nav:controller:deepLinkHandled");
            this.f = g != null ? g.booleanValue() : false;
        }
    }

    public Bundle Y() {
        it1[] it1VarArr;
        Bundle B0 = this.b.B0();
        if (this.f) {
            if (B0 == null) {
                Map h = dc1.h();
                if (h.isEmpty()) {
                    it1VarArr = new it1[0];
                } else {
                    ArrayList arrayList = new ArrayList(h.size());
                    for (Map.Entry entry : h.entrySet()) {
                        arrayList.add(ms2.a((String) entry.getKey(), entry.getValue()));
                    }
                    it1VarArr = (it1[]) arrayList.toArray(new it1[0]);
                }
                B0 = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
                w82.a(B0);
            }
            w82.c(w82.a(B0), "android-support-nav:controller:deepLinkHandled", this.f);
        }
        return B0;
    }

    public void Z(int i) {
        this.b.D0(z().b(i), null);
    }

    public void a0(int i, Bundle bundle) {
        this.b.D0(z().b(i), bundle);
    }

    public void b0(zk1 zk1Var) {
        v11.e(zk1Var, "graph");
        this.b.C0(zk1Var);
    }

    public void c0(zk1 zk1Var, Bundle bundle) {
        v11.e(zk1Var, "graph");
        this.b.D0(zk1Var, bundle);
    }

    public void d0(p61 p61Var) {
        v11.e(p61Var, "owner");
        this.b.E0(p61Var);
    }

    public void e0(fy2 fy2Var) {
        v11.e(fy2Var, "viewModelStore");
        this.b.F0(fy2Var);
    }

    public void i(c cVar) {
        v11.e(cVar, "listener");
        this.b.o(cVar);
    }

    public final void i0(qk1 qk1Var, Bundle bundle) {
        v11.e(qk1Var, "request");
        v11.e(bundle, "args");
        Intent intent = new Intent();
        intent.setDataAndType(qk1Var.c(), qk1Var.b());
        intent.setAction(qk1Var.a());
        w82.l(w82.a(bundle), "android-support-nav:controller:deepLinkIntent", intent);
    }

    public final boolean j() {
        Activity activity;
        if (this.f || (activity = this.d) == null) {
            return false;
        }
        v11.b(activity);
        return C(activity.getIntent());
    }

    public final boolean k(int i) {
        return this.b.p(i);
    }

    public pk1 l() {
        return new pk1(this);
    }

    public final b m(fm1 fm1Var) {
        v11.e(fm1Var, "navigator");
        return new b(this, fm1Var);
    }

    public final sk1 n(int i, sk1 sk1Var) {
        return this.b.C(i, sk1Var);
    }

    public final sk1 p(sk1 sk1Var, int i, boolean z, sk1 sk1Var2) {
        v11.e(sk1Var, "<this>");
        return this.b.E(sk1Var, i, z, sk1Var2);
    }

    public ui1 s(int i) {
        return this.b.J(i);
    }

    public final Context t() {
        return this.a;
    }

    public ui1 u() {
        return this.b.K();
    }

    public sk1 v() {
        return this.b.L();
    }

    public zk1 x() {
        return this.b.M();
    }

    public final bj1 y() {
        return this.c;
    }

    public il1 z() {
        return (il1) this.i.getValue();
    }
}
