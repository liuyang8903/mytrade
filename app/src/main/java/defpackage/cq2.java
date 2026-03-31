package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class cq2 implements rb0 {
    private final bw0 a;
    private final dw0 b;
    private final Context c;
    private final String d;
    private final ra1 e;
    private final Set f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;

        a(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new a(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            return qg.a(true);
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, s80 s80Var) {
            return ((a) create(obj, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends x91 implements lv0 {
        final /* synthetic */ Context m;
        final /* synthetic */ String n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, String str) {
            super(0);
            this.m = context;
            this.n = str;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences invoke() {
            SharedPreferences sharedPreferences = this.m.getSharedPreferences(this.n, 0);
            k61.d(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class c {
        public static final c a = new c();

        private c() {
        }

        public static final boolean a(Context context, String str) {
            k61.e(context, "context");
            k61.e(str, "name");
            return context.deleteSharedPreferences(str);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends u80 {
        Object m;
        /* synthetic */ Object n;
        int p;

        d(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return cq2.this.c(null, this);
        }
    }

    private cq2(lv0 lv0Var, Set set, bw0 bw0Var, dw0 dw0Var, Context context, String str) {
        this.a = bw0Var;
        this.b = dw0Var;
        this.c = context;
        this.d = str;
        this.e = va1.a(lv0Var);
        this.f = set == eq2.a() ? null : j20.z0(set);
    }

    private final void d(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            c.a(context, str);
            return;
        }
        File g = g(context, str);
        File f = f(g);
        g.delete();
        f.delete();
    }

    private final SharedPreferences e() {
        return (SharedPreferences) this.e.getValue();
    }

    private final File f(File file) {
        return new File(file.getPath() + ".bak");
    }

    private final File g(Context context, String str) {
        return new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), str + ".xml");
    }

    @Override // defpackage.rb0
    public Object a(Object obj, s80 s80Var) {
        return this.b.b(new fq2(e(), this.f), obj, s80Var);
    }

    @Override // defpackage.rb0
    public Object b(s80 s80Var) {
        Context context;
        String str;
        SharedPreferences.Editor edit = e().edit();
        Set set = this.f;
        if (set == null) {
            edit.clear();
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                edit.remove((String) it.next());
            }
        }
        if (!edit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (e().getAll().isEmpty() && (context = this.c) != null && (str = this.d) != null) {
            d(context, str);
        }
        Set set2 = this.f;
        if (set2 != null) {
            set2.clear();
        }
        return b83.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        if (r5.isEmpty() == false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // defpackage.rb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(java.lang.Object r5, defpackage.s80 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof cq2.d
            if (r0 == 0) goto L13
            r0 = r6
            cq2$d r0 = (cq2.d) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            cq2$d r0 = new cq2$d
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.n
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.p
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.m
            cq2 r5 = (defpackage.cq2) r5
            defpackage.bf2.b(r6)
            goto L46
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            defpackage.bf2.b(r6)
            bw0 r6 = r4.a
            r0.m = r4
            r0.p = r3
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            r5 = r4
        L46:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r0 = 0
            if (r6 != 0) goto L54
            java.lang.Boolean r5 = defpackage.qg.a(r0)
            return r5
        L54:
            java.util.Set r6 = r5.f
            if (r6 != 0) goto L6e
            android.content.SharedPreferences r5 = r5.e()
            java.util.Map r5 = r5.getAll()
            java.lang.String r6 = "sharedPrefs.all"
            defpackage.k61.d(r5, r6)
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L6c
            goto L95
        L6c:
            r3 = r0
            goto L95
        L6e:
            android.content.SharedPreferences r5 = r5.e()
            boolean r1 = defpackage.dy1.a(r6)
            if (r1 == 0) goto L7f
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L7f
            goto L6c
        L7f:
            java.util.Iterator r6 = r6.iterator()
        L83:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L6c
            java.lang.Object r1 = r6.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = r5.contains(r1)
            if (r1 == 0) goto L83
        L95:
            java.lang.Boolean r5 = defpackage.qg.a(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq2.c(java.lang.Object, s80):java.lang.Object");
    }

    public /* synthetic */ cq2(Context context, String str, Set set, bw0 bw0Var, dw0 dw0Var, int i, qc0 qc0Var) {
        this(context, str, (i & 4) != 0 ? eq2.a() : set, (i & 8) != 0 ? new a(null) : bw0Var, dw0Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cq2(Context context, String str, Set set, bw0 bw0Var, dw0 dw0Var) {
        this(new b(context, str), set, bw0Var, dw0Var, context, str);
        k61.e(context, "context");
        k61.e(str, "sharedPreferencesName");
        k61.e(set, "keysToMigrate");
        k61.e(bw0Var, "shouldRunMigration");
        k61.e(dw0Var, "migrate");
    }
}
