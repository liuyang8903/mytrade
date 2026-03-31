package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.e2;
import net.metaquotes.channels.q;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ze extends q {
    private final e2 e;
    private p11 f;
    private TextView g;
    private TextView h;
    private ImageView i;
    private ImageView j;

    public ze(Context context, View view, e2 e2Var) {
        super(context, view);
        this.e = e2Var;
        u();
    }

    private void u() {
        this.g = (TextView) b(ma2.f3);
        this.h = (TextView) b(ma2.e3);
        this.i = (ImageView) b(ma2.d3);
        ImageView imageView = (ImageView) b(ma2.c3);
        this.j = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: ye
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ze.this.v(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(View view) {
        p11 p11Var = this.f;
        if (p11Var != null) {
            p11Var.a();
        }
        g();
    }

    private void x(cl0 cl0Var) {
        if (!cl0Var.s()) {
            if (cl0Var.r()) {
                this.i.setImageResource(ea2.i);
            }
        } else {
            Bitmap bitmap = this.e.n0((MessageAttachment) cl0Var.h().get(0)).b;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                this.i.setImageBitmap(bitmap);
            }
        }
    }

    private boolean y(cl0 cl0Var) {
        if (cl0Var.e() == null) {
            return false;
        }
        this.i.setImageBitmap(cl0Var.e());
        return true;
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return ma2.h3;
    }

    public ze t() {
        h(this.j);
        return this;
    }

    public ze w(p11 p11Var) {
        this.f = p11Var;
        return this;
    }

    public void z(cl0 cl0Var) {
        e2 e2Var;
        ChatDialog J;
        super.g();
        if (cl0Var == null || (e2Var = this.e) == null || (J = e2Var.J(cl0Var.c())) == null) {
            return;
        }
        super.n();
        String e = cl0Var.u() ? e(hb2.C0) : J.isChannel() ? J.name : this.e.m1(cl0Var.a());
        String i = cl0Var.i();
        this.i.setImageDrawable(null);
        if (cl0Var.s()) {
            if (TextUtils.isEmpty(i)) {
                i = e(hb2.C);
            }
            x(cl0Var);
        } else if (cl0Var.r()) {
            if (TextUtils.isEmpty(i)) {
                i = e(hb2.z);
            }
            x(cl0Var);
        }
        boolean z = this.i.getDrawable() != null;
        if (!z) {
            z = y(cl0Var);
        }
        p(this.i, z);
        w03.c(this.g, e);
        w03.c(this.h, i);
    }
}
