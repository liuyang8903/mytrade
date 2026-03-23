package net.metaquotes.channels;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.c12;
import defpackage.h70;
import defpackage.m21;
import defpackage.p12;
import defpackage.pf1;
import defpackage.q52;
import defpackage.t92;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.r;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class r extends PopupWindow {
    private a a;
    private List b;
    private b c;
    private TextView d;
    private ViewGroup e;
    private Context f;
    private c g;
    private DialogInterface.OnClickListener h;
    private RecyclerView i;
    private final t92 j;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class a extends m21 {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: net.metaquotes.channels.r$a$a, reason: collision with other inner class name */
        public class C0129a extends RecyclerView.d0 {
            private final TextView u;

            public C0129a(View view) {
                super(view);
                this.u = (TextView) view.findViewById(c12.v0);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void R(MenuItem menuItem, View view) {
                if (r.this.g == null || !menuItem.isEnabled()) {
                    return;
                }
                r.this.g.a(menuItem);
                r.this.dismiss();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void S(View view) {
                if (r.this.h != null) {
                    r.this.h.onClick(null, l());
                }
                r.this.dismiss();
            }

            public void Q(Object obj) {
                if (obj instanceof MenuItem) {
                    final MenuItem menuItem = (MenuItem) obj;
                    this.u.setEnabled(menuItem.isEnabled());
                    this.u.setText(menuItem.getTitle());
                    this.u.setCompoundDrawables(menuItem.getIcon(), null, null, null);
                    this.u.setBackgroundDrawable(new q52(-7829368));
                    this.u.setOnClickListener(new View.OnClickListener() { // from class: fg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            r.a.C0129a.this.R(menuItem, view);
                        }
                    });
                }
                if (obj instanceof CharSequence) {
                    this.u.setText((CharSequence) obj);
                    this.u.setBackgroundDrawable(new q52(-7829368));
                    this.u.setOnClickListener(new View.OnClickListener() { // from class: gg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            r.a.C0129a.this.S(view);
                        }
                    });
                }
            }
        }

        public a() {
        }

        @Override // defpackage.m21
        protected boolean I(Object obj, Object obj2) {
            return false;
        }

        @Override // defpackage.m21
        protected boolean J(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // defpackage.m21
        protected int O(int i) {
            return p12.M;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: T, reason: merged with bridge method [inline-methods] */
        public void P(C0129a c0129a, Object obj) {
            c0129a.Q(obj);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: U, reason: merged with bridge method [inline-methods] */
        public C0129a R(View view, int i) {
            return new C0129a(view);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends FrameLayout implements View.OnClickListener {
        private View m;
        private View n;

        public b(Context context) {
            super(context);
            d(context);
        }

        private boolean c(int i) {
            int i2;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.m.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.n.getLayoutParams();
            int i3 = i / 64;
            if (i >= 1440) {
                i2 = 9;
            } else if (i >= 1280) {
                i2 = 8;
            } else {
                if (i < 960 && getMeasuredWidth() <= getMeasuredHeight() && !r.this.j.a()) {
                    return false;
                }
                i2 = 6;
            }
            if (i2 > i3) {
                return false;
            }
            float f = (i3 - i2) / 2.0f;
            layoutParams.weight = f;
            layoutParams2.weight = f;
            this.m.setLayoutParams(layoutParams);
            this.n.setLayoutParams(layoutParams2);
            return true;
        }

        private void d(Context context) {
            View.inflate(context, p12.k, this);
            this.m = findViewById(c12.T1);
            this.n = findViewById(c12.C3);
            View findViewById = findViewById(c12.s4);
            this.m.setOnClickListener(this);
            this.n.setOnClickListener(this);
            findViewById.setOnClickListener(this);
            r rVar = r.this;
            rVar.i = (RecyclerView) rVar.c.findViewById(c12.o3);
            r.this.i.setLayoutManager(new LinearLayoutManager(context));
            r rVar2 = r.this;
            rVar2.a = rVar2.new a();
            r.this.i.setAdapter(r.this.a);
            measure(0, 0);
            setTranslationY(getMeasuredHeight() + (r.this.a.a() * pf1.b(48.0f)));
            setAlpha(0.0f);
            animate().translationY(0.0f).alpha(1.0f).setDuration(200L);
        }

        public void a(CharSequence[] charSequenceArr) {
            if (charSequenceArr == null) {
                return;
            }
            r.this.b.clear();
            for (CharSequence charSequence : charSequenceArr) {
                r.this.b.add(charSequence);
            }
            r.this.a.S(r.this.b);
        }

        public void b(Menu menu) {
            if (menu == null) {
                return;
            }
            r.this.b.clear();
            for (int i = 0; i < menu.size(); i++) {
                r.this.b.add(menu.getItem(i));
            }
            r.this.a.S(r.this.b);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            r.this.dismiss();
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (c((int) ((getMeasuredWidth() * 160.0f) / getResources().getDisplayMetrics().densityDpi))) {
                this.m.setVisibility(0);
                this.n.setVisibility(0);
            } else {
                this.m.setVisibility(8);
                this.n.setVisibility(8);
            }
            super.onMeasure(i, i2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface c {
        boolean a(MenuItem menuItem);
    }

    public r(Context context, t92 t92Var) {
        super(-1, -2);
        this.b = new ArrayList();
        this.j = t92Var;
        this.f = context;
        b bVar = new b(context);
        this.c = bVar;
        this.d = (TextView) bVar.findViewById(c12.k4);
        this.e = (ViewGroup) this.c.findViewById(c12.y1);
        setFocusable(true);
        setOutsideTouchable(true);
        setContentView(this.c);
        setAnimationStyle(0);
        setBackgroundDrawable(new ColorDrawable(0));
    }

    public void j(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        this.c.a(charSequenceArr);
        this.h = onClickListener;
    }

    public void k(Menu menu) {
        this.c.b(menu);
        if (menu instanceof h70) {
            h70 h70Var = (h70) menu;
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(h70Var.a());
            }
            View b2 = h70Var.b();
            if (b2 != null) {
                this.e.removeAllViews();
                this.e.addView(b2);
            }
        }
    }

    public void l(c cVar) {
        this.g = cVar;
    }

    public void m(CharSequence charSequence) {
        ViewGroup viewGroup;
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(charSequence);
            if (this.d.getParent() != null || (viewGroup = this.e) == null) {
                return;
            }
            viewGroup.removeAllViews();
            this.e.addView(this.d);
        }
    }
}
