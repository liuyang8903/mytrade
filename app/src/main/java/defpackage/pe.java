package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import net.metaquotes.channels.q;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class pe extends q {
    private TextSwitcher e;
    private dx0 f;
    private a g;
    private int h;
    private int i;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private enum a {
        VISIBLE,
        GONE
    }

    public pe(Context context, View view) {
        super(context, view);
        this.g = a.GONE;
        this.i = -1;
        w();
    }

    private void w() {
        TextSwitcher textSwitcher = (TextSwitcher) b(c12.g4);
        this.e = textSwitcher;
        textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: ne
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                View x;
                x = pe.this.x();
                return x;
            }
        });
        b(c12.m1).setOnClickListener(new View.OnClickListener() { // from class: oe
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                pe.this.y(view);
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
        dx0 dx0Var;
        if (this.g != a.VISIBLE || (dx0Var = this.f) == null) {
            return;
        }
        dx0Var.a();
    }

    public pe A(dx0 dx0Var) {
        this.f = dx0Var;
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
            o5.A(this.d);
        } else {
            o5.C(this.d);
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
        return c12.b0;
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
