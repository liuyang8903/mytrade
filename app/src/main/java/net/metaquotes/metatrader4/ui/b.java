package net.metaquotes.metatrader4.ui;

import android.content.Intent;
import android.os.Bundle;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.ci;
import defpackage.j93;
import defpackage.k61;
import defpackage.l61;
import defpackage.lb3;
import defpackage.lo1;
import defpackage.ml1;
import defpackage.nw2;
import defpackage.oz1;
import defpackage.p71;
import defpackage.qb3;
import defpackage.s80;
import defpackage.tr0;
import defpackage.u80;
import defpackage.up2;
import defpackage.w90;
import defpackage.wp2;
import net.metaquotes.channels.f1;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class b extends lb3 {
    private final oz1 b;
    private final j93 c;
    private final f1 d;
    private final lo1 e;
    private final up2 f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: net.metaquotes.metatrader4.ui.b$a$a, reason: collision with other inner class name */
        public static final class C0141a implements a {
            private final int a;
            private final int b;
            private final Bundle c;

            public C0141a(int i, int i2, Bundle bundle) {
                this.a = i;
                this.b = i2;
                this.c = bundle;
            }

            public final Bundle a() {
                return this.c;
            }

            public final int b() {
                return this.b;
            }

            public final int c() {
                return this.a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0141a)) {
                    return false;
                }
                C0141a c0141a = (C0141a) obj;
                return this.a == c0141a.a && this.b == c0141a.b && k61.a(this.c, c0141a.c);
            }

            public int hashCode() {
                int i = ((this.a * 31) + this.b) * 31;
                Bundle bundle = this.c;
                return i + (bundle == null ? 0 : bundle.hashCode());
            }

            public String toString() {
                return "NavigateTo(host=" + this.a + ", destination=" + this.b + ", args=" + this.c + ")";
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: net.metaquotes.metatrader4.ui.b$b, reason: collision with other inner class name */
    static final class C0142b extends nw2 implements bw0 {
        int n;
        final /* synthetic */ Intent o;
        final /* synthetic */ b p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0142b(Intent intent, b bVar, s80 s80Var) {
            super(2, s80Var);
            this.o = intent;
            this.p = bVar;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new C0142b(this.o, this.p, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                Intent intent = this.o;
                if (intent == null) {
                    return b83.a;
                }
                b bVar = this.p;
                this.n = 1;
                if (bVar.j(intent, this) == e) {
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
            return ((C0142b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends u80 {
        Object m;
        Object n;
        /* synthetic */ Object o;
        int q;

        c(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return b.this.j(null, this);
        }
    }

    public b(oz1 oz1Var, j93 j93Var, f1 f1Var) {
        k61.e(oz1Var, "openNotification");
        k61.e(j93Var, "_mDeepLinks");
        k61.e(f1Var, "globalSearch");
        this.b = oz1Var;
        this.c = j93Var;
        this.d = f1Var;
        lo1 b = wp2.b(0, 0, null, 7, null);
        this.e = b;
        this.f = tr0.a(b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0095, code lost:
    
        if (r2.b(r4, r0) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0097, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        if (l(r2, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(android.content.Intent r7, defpackage.s80 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof net.metaquotes.metatrader4.ui.b.c
            if (r0 == 0) goto L13
            r0 = r8
            net.metaquotes.metatrader4.ui.b$c r0 = (net.metaquotes.metatrader4.ui.b.c) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            net.metaquotes.metatrader4.ui.b$c r0 = new net.metaquotes.metatrader4.ui.b$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.o
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.q
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.n
            nz1 r7 = (defpackage.nz1) r7
            java.lang.Object r7 = r0.m
            android.content.Intent r7 = (android.content.Intent) r7
            defpackage.bf2.b(r8)
            goto L98
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            java.lang.Object r7 = r0.n
            nz1 r7 = (defpackage.nz1) r7
            java.lang.Object r2 = r0.m
            android.content.Intent r2 = (android.content.Intent) r2
            defpackage.bf2.b(r8)
            r8 = r7
            r7 = r2
            goto L77
        L4a:
            defpackage.bf2.b(r8)
            oz1 r8 = r6.b
            nz1 r8 = r8.a(r7)
            boolean r2 = r8 instanceof nz1.b
            if (r2 == 0) goto L5b
            r6.k(r7)
            goto L77
        L5b:
            boolean r2 = r8 instanceof nz1.a
            if (r2 == 0) goto L9e
            r2 = r8
            nz1$a r2 = (nz1.a) r2
            android.os.Bundle r2 = r2.a()
            r0.m = r7
            java.lang.Object r5 = defpackage.hs2.a(r8)
            r0.n = r5
            r0.q = r4
            java.lang.Object r2 = r6.l(r2, r0)
            if (r2 != r1) goto L77
            goto L97
        L77:
            net.metaquotes.metatrader4.terminal.a r2 = net.metaquotes.metatrader4.terminal.a.r0()
            if (r2 == 0) goto L9b
            j93 r2 = r6.c
            android.net.Uri r4 = r7.getData()
            java.lang.Object r7 = defpackage.hs2.a(r7)
            r0.m = r7
            java.lang.Object r7 = defpackage.hs2.a(r8)
            r0.n = r7
            r0.q = r3
            java.lang.Object r7 = r2.b(r4, r0)
            if (r7 != r1) goto L98
        L97:
            return r1
        L98:
            b83 r7 = defpackage.b83.a
            return r7
        L9b:
            b83 r7 = defpackage.b83.a
            return r7
        L9e:
            yv1 r7 = new yv1
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.b.j(android.content.Intent, s80):java.lang.Object");
    }

    private final void k(Intent intent) {
        if (k61.a("android.intent.action.SEARCH", intent.getAction())) {
            String stringExtra = intent.getStringExtra("query");
            if (stringExtra != null) {
                int length = stringExtra.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = k61.g(stringExtra.charAt(!z ? i : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                stringExtra = stringExtra.subSequence(i, length + 1).toString();
            }
            this.d.b(stringExtra);
        }
    }

    private final Object l(Bundle bundle, s80 s80Var) {
        Object a2 = this.e.a(new a.C0141a(R.id.content, ml1.j() ? R.id.nav_tablet_channels : R.id.nav_chat_dialogs_mt5, bundle), s80Var);
        return a2 == l61.e() ? a2 : b83.a;
    }

    public final up2 h() {
        return this.f;
    }

    public final p71 i(Intent intent) {
        p71 b;
        b = ci.b(qb3.a(this), null, null, new C0142b(intent, this, null), 3, null);
        return b;
    }
}
