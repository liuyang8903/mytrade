package net.metaquotes.metatrader4.ui.common;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ViewFlipper;
import defpackage.hl0;
import defpackage.i80;
import defpackage.jg2;
import defpackage.k61;
import defpackage.ll0;
import defpackage.ml0;
import defpackage.ml1;
import defpackage.r1;
import defpackage.ya0;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.common.EmptyDataStub;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class EmptyDataStub extends net.metaquotes.metatrader4.ui.common.a {
    public jg2 o;
    private ViewFlipper p;
    private Button q;
    private TextView r;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public static final a n = new a("QUOTES", 0, R.drawable.ic_background_quotes);
        public static final a o = new a("CHART", 1, R.drawable.ic_background_charts);
        public static final a p = new a("TRADE", 2, R.drawable.ic_background_trade);
        public static final a q = new a("HISTORY", 3, R.drawable.ic_background_history);
        public static final a r = new a("NEWS", 4, R.drawable.ic_no_news);
        public static final a s = new a("FAVOURITE_NEWS", 5, R.drawable.ic_no_news);
        public static final a t = new a("MAIL", 6, R.drawable.ic_no_news);
        public static final a u = new a("ACCOUNTS", 7, R.drawable.ic_background_accounts);
        private static final /* synthetic */ a[] v;
        private static final /* synthetic */ ll0 w;
        private final int m;

        static {
            a[] d = d();
            v = d;
            w = ml0.a(d);
        }

        private a(String str, int i, int i2) {
            this.m = i2;
        }

        private static final /* synthetic */ a[] d() {
            return new a[]{n, o, p, q, r, s, t, u};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) v.clone();
        }

        public final int e() {
            return this.m;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.p.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.r.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.s.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.t.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyDataStub(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k61.e(context, "context");
        ((ya0) hl0.a(context, ya0.class)).d(this);
        setVisibility(8);
        View.inflate(context, R.layout.view_accounts_empty_stub, this);
        View findViewById = findViewById(R.id.stub_view_flipper);
        k61.d(findViewById, "findViewById(...)");
        this.p = (ViewFlipper) findViewById;
        View findViewById2 = findViewById(R.id.tv_stub_text);
        k61.d(findViewById2, "findViewById(...)");
        this.r = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.btn_add_account);
        k61.d(findViewById3, "findViewById(...)");
        Button button = (Button) findViewById3;
        this.q = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: gk0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmptyDataStub.f(EmptyDataStub.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(EmptyDataStub emptyDataStub, View view) {
        emptyDataStub.getRouter().d(ml1.j() ? R.id.content_dialog : R.id.content, R.id.nav_account_type, new r1().b());
    }

    public final void g() {
        setVisibility(8);
    }

    public final jg2 getRouter() {
        jg2 jg2Var = this.o;
        if (jg2Var != null) {
            return jg2Var;
        }
        k61.r("router");
        return null;
    }

    public final void h(a aVar) {
        k61.e(aVar, "stubIcon");
        setVisibility(0);
        if (ml1.j() && (aVar == a.p || aVar == a.q || aVar == a.o)) {
            this.p.setDisplayedChild(1);
            return;
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        int i = (r0 != null ? r0.accountsTotal() : 0) > 0 ? 1 : 0;
        if (i != 0) {
            int i2 = b.a[aVar.ordinal()];
            String string = i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? "" : getContext().getString(R.string.empty_mail_list) : getContext().getString(R.string.empty_favorites_news) : getContext().getString(R.string.empty_news_list) : getContext().getString(R.string.empty_history) : getContext().getString(R.string.no_positions);
            k61.b(string);
            this.r.setText(string);
            this.r.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, i80.e(getContext(), aVar.e()), (Drawable) null, (Drawable) null);
        }
        this.p.setDisplayedChild(i);
    }

    public final void setRouter(jg2 jg2Var) {
        k61.e(jg2Var, "<set-?>");
        this.o = jg2Var;
    }
}
