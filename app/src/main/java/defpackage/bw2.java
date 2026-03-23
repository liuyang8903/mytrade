package defpackage;

import android.graphics.Bitmap;
import android.widget.ImageView;
import java.util.concurrent.ExecutorService;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class bw2 extends wb {
    private d2 d;
    private final ExecutorService e;
    final ty1 f = new ty1() { // from class: yv2
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            bw2.this.l(i, i2, obj);
        }
    };

    public bw2(ExecutorService executorService) {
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
            imageView.setImageDrawable(new fb(imageView.getContext(), str, str2, bitmap));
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
            final String b = ty.b((ChatUser) this.a);
            final String e = ty.e((ChatUser) this.a);
            ob1.a().c(new Runnable() { // from class: aw2
                @Override // java.lang.Runnable
                public final void run() {
                    bw2.this.m(e, b, b0);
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
        this.e.execute(new Runnable() { // from class: zv2
            @Override // java.lang.Runnable
            public final void run() {
                bw2.this.n(z);
            }
        });
    }

    @Override // defpackage.wb
    public void a() {
        p(false);
    }

    @Override // defpackage.wb
    public boolean d() {
        return super.d() && this.a != null;
    }

    @Override // defpackage.wb
    protected void f() {
        Publisher.subscribe(1020, this.f);
    }

    @Override // defpackage.wb
    protected void g() {
        Publisher.unsubscribe(1020, this.f);
    }

    protected bw2 q(d2 d2Var) {
        this.d = d2Var;
        return this;
    }
}
