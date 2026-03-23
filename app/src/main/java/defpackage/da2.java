package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class da2 extends bt0 {
    private om a;
    private final Handler b;

    public da2(om omVar) {
        v11.e(omVar, "backend");
        this.a = omVar;
        this.b = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(f52 f52Var, List list) {
        f52Var.a(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(f52 f52Var, Exception exc) {
        f52Var.b(exc);
    }

    @Override // defpackage.bt0
    protected Class c() {
        return aa2.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.bt0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(aa2 aa2Var) {
        v11.e(aa2Var, "command");
        final ArrayList arrayList = new ArrayList();
        final f52 a = aa2Var.a();
        try {
            this.a.nativeSearch(aa2Var.b(), arrayList);
            this.b.post(new Runnable() { // from class: ba2
                @Override // java.lang.Runnable
                public final void run() {
                    da2.h(f52.this, arrayList);
                }
            });
        } catch (Exception e) {
            this.b.post(new Runnable() { // from class: ca2
                @Override // java.lang.Runnable
                public final void run() {
                    da2.i(f52.this, e);
                }
            });
        }
    }
}
