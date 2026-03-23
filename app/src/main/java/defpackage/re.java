package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.d2;
import net.metaquotes.channels.q;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class re extends q {
    private final d2 e;
    private dx0 f;
    private TextView g;
    private TextView h;
    private ImageView i;
    private ImageView j;

    public re(Context context, View view, d2 d2Var) {
        super(context, view);
        this.e = d2Var;
        u();
    }

    private void u() {
        this.g = (TextView) b(c12.k3);
        this.h = (TextView) b(c12.j3);
        this.i = (ImageView) b(c12.i3);
        ImageView imageView = (ImageView) b(c12.h3);
        this.j = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: qe
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                re.this.v(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(View view) {
        dx0 dx0Var = this.f;
        if (dx0Var != null) {
            dx0Var.a();
        }
        g();
    }

    private void x(pi0 pi0Var) {
        if (!pi0Var.s()) {
            if (pi0Var.r()) {
                this.i.setImageResource(u02.i);
            }
        } else {
            Bitmap bitmap = this.e.n0((MessageAttachment) pi0Var.h().get(0)).b;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                this.i.setImageBitmap(bitmap);
            }
        }
    }

    private boolean y(pi0 pi0Var) {
        if (pi0Var.e() == null) {
            return false;
        }
        this.i.setImageBitmap(pi0Var.e());
        return true;
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return c12.m3;
    }

    public re t() {
        h(this.j);
        return this;
    }

    public re w(dx0 dx0Var) {
        this.f = dx0Var;
        return this;
    }

    public void z(pi0 pi0Var) {
        d2 d2Var;
        ChatDialog J;
        super.g();
        if (pi0Var == null || (d2Var = this.e) == null || (J = d2Var.J(pi0Var.c())) == null) {
            return;
        }
        super.n();
        String e = pi0Var.u() ? e(x12.C0) : J.isChannel() ? J.name : this.e.m1(pi0Var.a());
        String i = pi0Var.i();
        this.i.setImageDrawable(null);
        if (pi0Var.s()) {
            if (TextUtils.isEmpty(i)) {
                i = e(x12.C);
            }
            x(pi0Var);
        } else if (pi0Var.r()) {
            if (TextUtils.isEmpty(i)) {
                i = e(x12.z);
            }
            x(pi0Var);
        }
        boolean z = this.i.getDrawable() != null;
        if (!z) {
            z = y(pi0Var);
        }
        p(this.i, z);
        uo2.c(this.g, e);
        uo2.c(this.h, i);
    }
}
