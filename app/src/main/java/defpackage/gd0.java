package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import java.util.concurrent.ExecutorService;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class gd0 extends wb {
    private d2 d;
    private final ExecutorService e;
    final ty1 f = new ty1() { // from class: ed0
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            gd0.this.m(i, i2, obj);
        }
    };

    public gd0(ExecutorService executorService) {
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
    public /* synthetic */ void n(fb fbVar) {
        if (d()) {
            ((ImageView) this.b.get()).setImageDrawable(fbVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(boolean z) {
        h("dal-", ((ChatDialog) this.a).id);
        if (d()) {
            p();
            Bitmap a0 = this.d.a0((ChatDialog) this.a);
            if (a0 == null) {
                a0 = mm.c(this.d, (ChatDialog) this.a);
            }
            if (a0 == null && !z) {
                this.d.D0((ChatDialog) this.a);
            }
            String a = jd0.a((ChatDialog) this.a);
            String b = ns2.b(a);
            Context l = l();
            if (l == null) {
                return;
            }
            final fb fbVar = new fb(l, b, a, a0);
            ob1.a().c(new Runnable() { // from class: fd0
                @Override // java.lang.Runnable
                public final void run() {
                    gd0.this.n(fbVar);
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
        this.e.execute(new Runnable() { // from class: dd0
            @Override // java.lang.Runnable
            public final void run() {
                gd0.this.o(z);
            }
        });
    }

    @Override // defpackage.wb
    public void a() {
        q(false);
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

    protected gd0 r(d2 d2Var) {
        this.d = d2Var;
        return this;
    }
}
