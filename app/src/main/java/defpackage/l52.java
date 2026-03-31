package defpackage;

import android.content.Context;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class l52 implements uc2 {
    private final String a;
    private final ae2 b;
    private final nv0 c;
    private final w90 d;
    private final Object e;
    private volatile tb0 f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements lv0 {
        final /* synthetic */ Context m;
        final /* synthetic */ l52 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, l52 l52Var) {
            super(0);
            this.m = context;
            this.n = l52Var;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            Context context = this.m;
            k61.d(context, "applicationContext");
            return k52.a(context, this.n.a);
        }
    }

    public l52(String str, ae2 ae2Var, nv0 nv0Var, w90 w90Var) {
        k61.e(str, "name");
        k61.e(nv0Var, "produceMigrations");
        k61.e(w90Var, "scope");
        this.a = str;
        this.b = ae2Var;
        this.c = nv0Var;
        this.d = w90Var;
        this.e = new Object();
    }

    @Override // defpackage.uc2
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public tb0 a(Context context, i91 i91Var) {
        tb0 tb0Var;
        k61.e(context, "thisRef");
        k61.e(i91Var, "property");
        tb0 tb0Var2 = this.f;
        if (tb0Var2 != null) {
            return tb0Var2;
        }
        synchronized (this.e) {
            try {
                if (this.f == null) {
                    Context applicationContext = context.getApplicationContext();
                    j52 j52Var = j52.a;
                    ae2 ae2Var = this.b;
                    nv0 nv0Var = this.c;
                    k61.d(applicationContext, "applicationContext");
                    this.f = j52Var.a(ae2Var, (List) nv0Var.invoke(applicationContext), this.d, new a(applicationContext, this));
                }
                tb0Var = this.f;
                k61.b(tb0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return tb0Var;
    }
}
