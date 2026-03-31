package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import defpackage.ar1;
import defpackage.qp1;
import defpackage.rr1;
import defpackage.rs1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class qp1 {
    public static final a j = new a(null);
    private static boolean k = true;
    private final Context a;
    private final fq1 b;
    private final jp1 c;
    private Activity d;
    private qr1 e;
    private boolean f;
    private final cy1 g;
    private boolean h;
    private final ra1 i;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class b extends us1 {
        private final rs1 g;
        final /* synthetic */ qp1 h;

        public b(qp1 qp1Var, rs1 rs1Var) {
            k61.e(rs1Var, "navigator");
            this.h = qp1Var;
            this.g = rs1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b83 s(b bVar, cp1 cp1Var) {
            super.f(cp1Var);
            return b83.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b83 t(b bVar, cp1 cp1Var, boolean z) {
            super.i(cp1Var, z);
            return b83.a;
        }

        @Override // defpackage.us1
        public cp1 b(ar1 ar1Var, Bundle bundle) {
            k61.e(ar1Var, "destination");
            return this.h.b.s(ar1Var, bundle);
        }

        @Override // defpackage.us1
        public void f(final cp1 cp1Var) {
            k61.e(cp1Var, "entry");
            this.h.b.Z(this, cp1Var, new lv0() { // from class: rp1
                @Override // defpackage.lv0
                public final Object invoke() {
                    b83 s;
                    s = qp1.b.s(qp1.b.this, cp1Var);
                    return s;
                }
            });
        }

        @Override // defpackage.us1
        public void i(final cp1 cp1Var, final boolean z) {
            k61.e(cp1Var, "popUpTo");
            this.h.b.h0(this, cp1Var, z, new lv0() { // from class: sp1
                @Override // defpackage.lv0
                public final Object invoke() {
                    b83 t;
                    t = qp1.b.t(qp1.b.this, cp1Var, z);
                    return t;
                }
            });
        }

        @Override // defpackage.us1
        public void j(cp1 cp1Var, boolean z) {
            k61.e(cp1Var, "popUpTo");
            super.j(cp1Var, z);
        }

        @Override // defpackage.us1
        public void k(cp1 cp1Var) {
            k61.e(cp1Var, "entry");
            super.k(cp1Var);
            this.h.b.v0(cp1Var);
        }

        @Override // defpackage.us1
        public void l(cp1 cp1Var) {
            k61.e(cp1Var, "backStackEntry");
            this.h.b.w0(this, cp1Var);
        }

        public final void q(cp1 cp1Var) {
            k61.e(cp1Var, "backStackEntry");
            super.l(cp1Var);
        }

        public final rs1 r() {
            return this.g;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface c {
        void a(qp1 qp1Var, ar1 ar1Var, Bundle bundle);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d extends cy1 {
        d() {
            super(false);
        }

        @Override // defpackage.cy1
        public void d() {
            qp1.this.Q();
        }
    }

    public qp1(Context context) {
        Object obj;
        k61.e(context, "context");
        this.a = context;
        this.b = new fq1(this, new lv0() { // from class: kp1
            @Override // defpackage.lv0
            public final Object invoke() {
                b83 H;
                H = qp1.H(qp1.this);
                return H;
            }
        });
        this.c = new jp1(context);
        Iterator it = xm2.f(context, new nv0() { // from class: lp1
            @Override // defpackage.nv0
            public final Object invoke(Object obj2) {
                Context h;
                h = qp1.h((Context) obj2);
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
        this.b.T().b(new lr1(this.b.T()));
        this.b.T().b(new x2(this.a));
        this.i = va1.a(new lv0() { // from class: mp1
            @Override // defpackage.lv0
            public final Object invoke() {
                qr1 I;
                I = qp1.I(qp1.this);
                return I;
            }
        });
    }

    private final boolean D(int[] iArr, Bundle[] bundleArr, boolean z) {
        ar1 M;
        hr1 hr1Var;
        int i = 0;
        if (z) {
            if (!this.b.I().isEmpty()) {
                hr1 S = this.b.S();
                k61.b(S);
                V(this, S.r(), true, false, 4, null);
            }
            while (i < iArr.length) {
                int i2 = iArr[i];
                int i3 = i + 1;
                Bundle bundle = bundleArr[i];
                final ar1 o = o(this, i2, null, 2, null);
                if (o == null) {
                    throw new IllegalStateException("Deep Linking failed: destination " + ar1.r.d(this.c, i2) + " cannot be found from the current destination " + v());
                }
                O(o, bundle, tr1.a(new nv0() { // from class: np1
                    @Override // defpackage.nv0
                    public final Object invoke(Object obj) {
                        b83 E;
                        E = qp1.E(ar1.this, this, (sr1) obj);
                        return E;
                    }
                }), null);
                i = i3;
            }
            this.f = true;
            return true;
        }
        hr1 S2 = this.b.S();
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            Bundle bundle2 = bundleArr[i4];
            if (i4 == 0) {
                M = this.b.S();
            } else {
                k61.b(S2);
                M = S2.M(i5);
            }
            if (M == null) {
                throw new IllegalStateException("Deep Linking failed: destination " + ar1.r.d(this.c, i5) + " cannot be found in graph " + S2);
            }
            if (i4 == iArr.length - 1) {
                rr1.a aVar = new rr1.a();
                hr1 S3 = this.b.S();
                k61.b(S3);
                O(M, bundle2, rr1.a.l(aVar, S3.r(), true, false, 4, null).b(0).c(0).a(), null);
            } else if (M instanceof hr1) {
                while (true) {
                    hr1Var = (hr1) M;
                    k61.b(hr1Var);
                    if (!(hr1Var.M(hr1Var.S()) instanceof hr1)) {
                        break;
                    }
                    M = hr1Var.M(hr1Var.S());
                }
                S2 = hr1Var;
            }
        }
        this.f = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 E(ar1 ar1Var, qp1 qp1Var, sr1 sr1Var) {
        k61.e(sr1Var, "$this$navOptions");
        sr1Var.a(new nv0() { // from class: op1
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 F;
                F = qp1.F((b5) obj);
                return F;
            }
        });
        if (ar1Var instanceof hr1) {
            Iterator it = ar1.r.e(ar1Var).iterator();
            while (true) {
                if (it.hasNext()) {
                    ar1 ar1Var2 = (ar1) it.next();
                    ar1 v = qp1Var.v();
                    if (k61.a(ar1Var2, v != null ? v.w() : null)) {
                        break;
                    }
                } else if (k) {
                    sr1Var.c(hr1.u.d(qp1Var.x()).r(), new nv0() { // from class: pp1
                        @Override // defpackage.nv0
                        public final Object invoke(Object obj) {
                            b83 G;
                            G = qp1.G((t32) obj);
                            return G;
                        }
                    });
                }
            }
        }
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 F(b5 b5Var) {
        k61.e(b5Var, "$this$anim");
        b5Var.e(0);
        b5Var.f(0);
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 G(t32 t32Var) {
        k61.e(t32Var, "$this$popUpTo");
        t32Var.c(true);
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 H(qp1 qp1Var) {
        qp1Var.h0();
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qr1 I(qp1 qp1Var) {
        qr1 qr1Var = qp1Var.e;
        return qr1Var == null ? new qr1(qp1Var.a, qp1Var.b.T()) : qr1Var;
    }

    private final void O(ar1 ar1Var, Bundle bundle, rr1 rr1Var, rs1.a aVar) {
        this.b.d0(ar1Var, bundle, rr1Var, aVar);
    }

    public static /* synthetic */ boolean T(qp1 qp1Var, String str, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return qp1Var.S(str, z, z2);
    }

    private final boolean U(int i, boolean z, boolean z2) {
        return this.b.o0(i, z, z2);
    }

    static /* synthetic */ boolean V(qp1 qp1Var, int i, boolean z, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        return qp1Var.U(i, z, z2);
    }

    private final boolean f0() {
        i12[] i12VarArr;
        int i = 0;
        if (!this.f) {
            return false;
        }
        Activity activity = this.d;
        k61.b(activity);
        Intent intent = activity.getIntent();
        Bundle extras = intent.getExtras();
        k61.b(extras);
        int[] intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
        k61.b(intArray);
        List l0 = f8.l0(intArray);
        ArrayList parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
        if (l0.size() < 2) {
            return false;
        }
        int intValue = ((Number) j20.D(l0)).intValue();
        if (parcelableArrayList != null) {
        }
        ar1 q = q(this, x(), intValue, false, null, 4, null);
        if (q instanceof hr1) {
            intValue = hr1.u.d((hr1) q).r();
        }
        ar1 v = v();
        if (v == null || intValue != v.r()) {
            return false;
        }
        xq1 l = l();
        Map h = lh1.h();
        if (h.isEmpty()) {
            i12VarArr = new i12[0];
        } else {
            ArrayList arrayList = new ArrayList(h.size());
            for (Map.Entry entry : h.entrySet()) {
                arrayList.add(f53.a((String) entry.getKey(), entry.getValue()));
            }
            i12VarArr = (i12[]) arrayList.toArray(new i12[0]);
        }
        Bundle a2 = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
        Bundle a3 = mj2.a(a2);
        k61.b(intent);
        mj2.l(a3, "android-support-nav:controller:deepLinkIntent", intent);
        Bundle bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
        if (bundle != null) {
            mj2.b(a3, bundle);
        }
        l.i(a2);
        for (Object obj : l0) {
            int i2 = i + 1;
            if (i < 0) {
                j20.s();
            }
            l.e(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i) : null);
            i = i2;
        }
        l.f().n();
        Activity activity2 = this.d;
        if (activity2 == null) {
            return true;
        }
        activity2.finish();
        return true;
    }

    private final boolean g0() {
        i12[] i12VarArr;
        Bundle h;
        ar1 v = v();
        k61.b(v);
        int r = v.r();
        for (hr1 w = v.w(); w != null; w = w.w()) {
            if (w.S() != r) {
                Map h2 = lh1.h();
                if (h2.isEmpty()) {
                    i12VarArr = new i12[0];
                } else {
                    ArrayList arrayList = new ArrayList(h2.size());
                    for (Map.Entry entry : h2.entrySet()) {
                        arrayList.add(f53.a((String) entry.getKey(), entry.getValue()));
                    }
                    i12VarArr = (i12[]) arrayList.toArray(new i12[0]);
                }
                Bundle a2 = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
                Bundle a3 = mj2.a(a2);
                Activity activity = this.d;
                if (activity != null) {
                    k61.b(activity);
                    if (activity.getIntent() != null) {
                        Activity activity2 = this.d;
                        k61.b(activity2);
                        if (activity2.getIntent().getData() != null) {
                            Activity activity3 = this.d;
                            k61.b(activity3);
                            Intent intent = activity3.getIntent();
                            k61.d(intent, "getIntent(...)");
                            mj2.l(a3, "android-support-nav:controller:deepLinkIntent", intent);
                            hr1 Q = this.b.Q();
                            Activity activity4 = this.d;
                            k61.b(activity4);
                            Intent intent2 = activity4.getIntent();
                            k61.d(intent2, "getIntent(...)");
                            ar1.b V = Q.V(gq1.a(intent2), true, true, Q);
                            if ((V != null ? V.f() : null) != null && (h = V.e().h(V.f())) != null) {
                                mj2.b(a3, h);
                            }
                        }
                    }
                }
                xq1.k(new xq1(this), w.r(), null, 2, null).i(a2).f().n();
                Activity activity5 = this.d;
                if (activity5 != null) {
                    activity5.finish();
                }
                return true;
            }
            r = w.r();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context h(Context context) {
        k61.e(context, "it");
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
            cy1 r0 = r3.g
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp1.h0():void");
    }

    public static /* synthetic */ ar1 o(qp1 qp1Var, int i, ar1 ar1Var, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestination");
        }
        if ((i2 & 2) != 0) {
            ar1Var = null;
        }
        return qp1Var.n(i, ar1Var);
    }

    public static /* synthetic */ ar1 q(qp1 qp1Var, ar1 ar1Var, int i, boolean z, ar1 ar1Var2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestinationComprehensive");
        }
        if ((i2 & 4) != 0) {
            ar1Var2 = null;
        }
        return qp1Var.p(ar1Var, i, z, ar1Var2);
    }

    private final String r(int[] iArr) {
        return this.b.G(iArr);
    }

    private final int w() {
        v7 I = this.b.I();
        int i = 0;
        if (dy1.a(I) && I.isEmpty()) {
            return 0;
        }
        Iterator<E> it = I.iterator();
        while (it.hasNext()) {
            if (!(((cp1) it.next()).e() instanceof hr1) && (i = i + 1) < 0) {
                j20.r();
            }
        }
        return i;
    }

    public ts1 A() {
        return this.b.P();
    }

    public final lt2 B() {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp1.C(android.content.Intent):boolean");
    }

    public void J(int i) {
        K(i, null);
    }

    public void K(int i, Bundle bundle) {
        L(i, bundle, null);
    }

    public void L(int i, Bundle bundle, rr1 rr1Var) {
        M(i, bundle, rr1Var, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M(int r11, android.os.Bundle r12, defpackage.rr1 r13, rs1.a r14) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp1.M(int, android.os.Bundle, rr1, rs1$a):void");
    }

    public void N(yq1 yq1Var, rr1 rr1Var) {
        k61.e(yq1Var, "request");
        this.b.b0(yq1Var, rr1Var);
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
        k61.e(str, "route");
        return this.b.l0(str, z, z2);
    }

    public void W(c cVar) {
        k61.e(cVar, "listener");
        this.b.x0(cVar);
    }

    public void X(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(this.a.getClassLoader());
        }
        this.b.y0(bundle);
        if (bundle != null) {
            Boolean g = bj2.g(bj2.a(bundle), "android-support-nav:controller:deepLinkHandled");
            this.f = g != null ? g.booleanValue() : false;
        }
    }

    public Bundle Y() {
        i12[] i12VarArr;
        Bundle B0 = this.b.B0();
        if (this.f) {
            if (B0 == null) {
                Map h = lh1.h();
                if (h.isEmpty()) {
                    i12VarArr = new i12[0];
                } else {
                    ArrayList arrayList = new ArrayList(h.size());
                    for (Map.Entry entry : h.entrySet()) {
                        arrayList.add(f53.a((String) entry.getKey(), entry.getValue()));
                    }
                    i12VarArr = (i12[]) arrayList.toArray(new i12[0]);
                }
                B0 = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
                mj2.a(B0);
            }
            mj2.c(mj2.a(B0), "android-support-nav:controller:deepLinkHandled", this.f);
        }
        return B0;
    }

    public void Z(int i) {
        this.b.D0(z().b(i), null);
    }

    public void a0(int i, Bundle bundle) {
        this.b.D0(z().b(i), bundle);
    }

    public void b0(hr1 hr1Var) {
        k61.e(hr1Var, "graph");
        this.b.C0(hr1Var);
    }

    public void c0(hr1 hr1Var, Bundle bundle) {
        k61.e(hr1Var, "graph");
        this.b.D0(hr1Var, bundle);
    }

    public void d0(ob1 ob1Var) {
        k61.e(ob1Var, "owner");
        this.b.E0(ob1Var);
    }

    public void e0(xb3 xb3Var) {
        k61.e(xb3Var, "viewModelStore");
        this.b.F0(xb3Var);
    }

    public void i(c cVar) {
        k61.e(cVar, "listener");
        this.b.o(cVar);
    }

    public final void i0(yq1 yq1Var, Bundle bundle) {
        k61.e(yq1Var, "request");
        k61.e(bundle, "args");
        Intent intent = new Intent();
        intent.setDataAndType(yq1Var.c(), yq1Var.b());
        intent.setAction(yq1Var.a());
        mj2.l(mj2.a(bundle), "android-support-nav:controller:deepLinkIntent", intent);
    }

    public final boolean j() {
        Activity activity;
        if (this.f || (activity = this.d) == null) {
            return false;
        }
        k61.b(activity);
        return C(activity.getIntent());
    }

    public final boolean k(int i) {
        return this.b.p(i);
    }

    public xq1 l() {
        return new xq1(this);
    }

    public final b m(rs1 rs1Var) {
        k61.e(rs1Var, "navigator");
        return new b(this, rs1Var);
    }

    public final ar1 n(int i, ar1 ar1Var) {
        return this.b.C(i, ar1Var);
    }

    public final ar1 p(ar1 ar1Var, int i, boolean z, ar1 ar1Var2) {
        k61.e(ar1Var, "<this>");
        return this.b.E(ar1Var, i, z, ar1Var2);
    }

    public cp1 s(int i) {
        return this.b.J(i);
    }

    public final Context t() {
        return this.a;
    }

    public cp1 u() {
        return this.b.K();
    }

    public ar1 v() {
        return this.b.L();
    }

    public hr1 x() {
        return this.b.M();
    }

    public final jp1 y() {
        return this.c;
    }

    public qr1 z() {
        return (qr1) this.i.getValue();
    }
}
