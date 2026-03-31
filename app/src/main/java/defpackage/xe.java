package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import net.metaquotes.channels.q;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class xe extends q {
    private TextSwitcher e;
    private p11 f;
    private a g;
    private int h;
    private int i;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private enum a {
        VISIBLE,
        GONE
    }

    public xe(Context context, View view) {
        super(context, view);
        this.g = a.GONE;
        this.i = -1;
        w();
    }

    private void w() {
        TextSwitcher textSwitcher = (TextSwitcher) b(ma2.a4);
        this.e = textSwitcher;
        textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: ve
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                View x;
                x = xe.this.x();
                return x;
            }
        });
        b(ma2.h1).setOnClickListener(new View.OnClickListener() { // from class: we
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xe.this.y(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ View x() {
        TextView textView = new TextView(this.a);
        textView.setTextColor(-1);
        textView.setTextSize(12.0f);
        textView.setIncludeFontPadding(false);
        textView.setPadding(4, 4, 4, 4);
        textView.setTextAlignment(4);
        textView.setGravity(17);
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(View view) {
        p11 p11Var;
        if (this.g != a.VISIBLE || (p11Var = this.f) == null) {
            return;
        }
        p11Var.a();
    }

    public xe A(p11 p11Var) {
        this.f = p11Var;
        return this;
    }

    public void B(int i) {
        this.h = i;
        E(i);
    }

    public void C(boolean z) {
        a aVar = z ? a.VISIBLE : a.GONE;
        if (this.g == aVar) {
            return;
        }
        if (aVar == a.VISIBLE) {
            p5.A(this.d);
        } else {
            p5.C(this.d);
        }
        this.g = aVar;
    }

    public void D(int i) {
        int i2 = this.i;
        if (i2 == -1 || i >= i2) {
            return;
        }
        this.i = -1;
    }

    public void E(int i) {
        if (i >= this.h) {
            return;
        }
        this.h = i;
        this.e.setText(i > 99 ? "99+" : String.valueOf(i));
        p(this.e, this.h > 0);
    }

    @Override // net.metaquotes.channels.q
    protected int c() {
        return ma2.Y;
    }

    public int u() {
        int i = this.i;
        this.i = -1;
        return i;
    }

    public int v() {
        return this.h;
    }

    public void z(int i) {
        this.i = i;
    }
}
