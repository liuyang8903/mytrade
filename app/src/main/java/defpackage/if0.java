package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import java.util.concurrent.ExecutorService;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class if0 extends ac {
    private e2 d;
    private final ExecutorService e;
    final e82 f = new e82() { // from class: gf0
        @Override // defpackage.e82
        public final void a(int i, int i2, Object obj) {
            if0.this.m(i, i2, obj);
        }
    };

    public if0(ExecutorService executorService) {
        this.e = executorService;
    }

    private Context l() {
        ImageView imageView = (ImageView) this.b.get();
        if (imageView != null) {
            return imageView.getContext();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(int i, int i2, Object obj) {
        Object obj2;
        if (((i == 1 && i2 == 32) || i == 2) && (obj2 = this.a) != null && (obj instanceof Long) && obj.equals(Long.valueOf(((ChatDialog) obj2).id))) {
            q(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(jb jbVar) {
        if (d()) {
            ((ImageView) this.b.get()).setImageDrawable(jbVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(boolean z) {
        h("dal-", ((ChatDialog) this.a).id);
        if (d()) {
            p();
            Bitmap a0 = this.d.a0((ChatDialog) this.a);
            if (a0 == null) {
                a0 = en.c(this.d, (ChatDialog) this.a);
            }
            if (a0 == null && !z) {
                this.d.D0((ChatDialog) this.a);
            }
            String a = lf0.a((ChatDialog) this.a);
            String b = g53.b(a);
            Context l = l();
            if (l == null) {
                return;
            }
            final jb jbVar = new jb(l, b, a, a0);
            qg1.a().c(new Runnable() { // from class: hf0
                @Override // java.lang.Runnable
                public final void run() {
                    if0.this.n(jbVar);
                }
            });
        }
    }

    private void p() {
        ChatDialog J = this.d.J(((ChatDialog) this.a).id);
        if (J != null) {
            this.a = J;
        }
    }

    private void q(final boolean z) {
        this.e.execute(new Runnable() { // from class: ff0
            @Override // java.lang.Runnable
            public final void run() {
                if0.this.o(z);
            }
        });
    }

    @Override // defpackage.ac
    public void a() {
        q(false);
    }

    @Override // defpackage.ac
    public boolean d() {
        return super.d() && this.a != null;
    }

    @Override // defpackage.ac
    protected void f() {
        Publisher.subscribe(1020, this.f);
    }

    @Override // defpackage.ac
    protected void g() {
        Publisher.unsubscribe(1020, this.f);
    }

    protected if0 r(e2 e2Var) {
        this.d = e2Var;
        return this;
    }
}
