package defpackage;

import android.graphics.Bitmap;
import android.widget.ImageView;
import java.util.concurrent.ExecutorService;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class r93 extends ac {
    private e2 d;
    private final ExecutorService e;
    final e82 f = new e82() { // from class: o93
        @Override // defpackage.e82
        public final void a(int i, int i2, Object obj) {
            r93.this.l(i, i2, obj);
        }
    };

    public r93(ExecutorService executorService) {
        this.e = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(int i, int i2, Object obj) {
        if (i != 2 || this.a == null) {
            return;
        }
        p(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(String str, String str2, Bitmap bitmap) {
        if (d()) {
            ImageView imageView = (ImageView) this.b.get();
            imageView.setImageDrawable(new jb(imageView.getContext(), str, str2, bitmap));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(boolean z) {
        Object obj = this.a;
        if (obj == null) {
            return;
        }
        h("ual-", ((ChatUser) obj).id);
        if (d()) {
            o();
            final Bitmap b0 = this.d.b0((ChatUser) this.a);
            if (b0 == null && !z) {
                this.d.E0((ChatUser) this.a);
            }
            final String b = lz.b((ChatUser) this.a);
            final String e = lz.e((ChatUser) this.a);
            qg1.a().c(new Runnable() { // from class: q93
                @Override // java.lang.Runnable
                public final void run() {
                    r93.this.m(e, b, b0);
                }
            });
        }
    }

    private void o() {
        ChatUser l1 = this.d.l1(((ChatUser) this.a).id);
        if (l1 != null) {
            this.a = l1;
        }
    }

    private void p(final boolean z) {
        this.e.execute(new Runnable() { // from class: p93
            @Override // java.lang.Runnable
            public final void run() {
                r93.this.n(z);
            }
        });
    }

    @Override // defpackage.ac
    public void a() {
        p(false);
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

    protected r93 q(e2 e2Var) {
        this.d = e2Var;
        return this;
    }
}
