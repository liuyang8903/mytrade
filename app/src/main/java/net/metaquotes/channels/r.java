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
import defpackage.c71;
import defpackage.kf2;
import defpackage.m80;
import defpackage.ma2;
import defpackage.nl1;
import defpackage.pk2;
import defpackage.za2;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.r;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
    private final pk2 j;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class a extends c71 {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: net.metaquotes.channels.r$a$a, reason: collision with other inner class name */
        public class C0119a extends RecyclerView.d0 {
            private final TextView u;

            public C0119a(View view) {
                super(view);
                this.u = (TextView) view.findViewById(ma2.s0);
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
                    this.u.setBackgroundDrawable(new kf2(-7829368));
                    this.u.setOnClickListener(new View.OnClickListener() { // from class: ng
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            r.a.C0119a.this.R(menuItem, view);
                        }
                    });
                }
                if (obj instanceof CharSequence) {
                    this.u.setText((CharSequence) obj);
                    this.u.setBackgroundDrawable(new kf2(-7829368));
                    this.u.setOnClickListener(new View.OnClickListener() { // from class: og
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            r.a.C0119a.this.S(view);
                        }
                    });
                }
            }
        }

        public a() {
        }

        @Override // defpackage.c71
        protected boolean I(Object obj, Object obj2) {
            return false;
        }

        @Override // defpackage.c71
        protected boolean J(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // defpackage.c71
        protected int O(int i) {
            return za2.L;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: T, reason: merged with bridge method [inline-methods] */
        public void P(C0119a c0119a, Object obj) {
            c0119a.Q(obj);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: U, reason: merged with bridge method [inline-methods] */
        public C0119a R(View view, int i) {
            return new C0119a(view);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
            View.inflate(context, za2.k, this);
            this.m = findViewById(ma2.O1);
            this.n = findViewById(ma2.w3);
            View findViewById = findViewById(ma2.m4);
            this.m.setOnClickListener(this);
            this.n.setOnClickListener(this);
            findViewById.setOnClickListener(this);
            r rVar = r.this;
            rVar.i = (RecyclerView) rVar.c.findViewById(ma2.j3);
            r.this.i.setLayoutManager(new LinearLayoutManager(context));
            r rVar2 = r.this;
            rVar2.a = rVar2.new a();
            r.this.i.setAdapter(r.this.a);
            measure(0, 0);
            setTranslationY(getMeasuredHeight() + (r.this.a.a() * nl1.b(48.0f)));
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface c {
        boolean a(MenuItem menuItem);
    }

    public r(Context context, pk2 pk2Var) {
        super(-1, -2);
        this.b = new ArrayList();
        this.j = pk2Var;
        this.f = context;
        b bVar = new b(context);
        this.c = bVar;
        this.d = (TextView) bVar.findViewById(ma2.e4);
        this.e = (ViewGroup) this.c.findViewById(ma2.t1);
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
        if (menu instanceof m80) {
            m80 m80Var = (m80) menu;
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(m80Var.a());
            }
            View b2 = m80Var.b();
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
