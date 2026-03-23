package net.metaquotes.metatrader4.ui.about;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.ar2;
import defpackage.g52;
import defpackage.jc;
import defpackage.l80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.of1;
import defpackage.oh;
import defpackage.q61;
import defpackage.qi2;
import defpackage.qu2;
import defpackage.sa0;
import defpackage.v11;
import defpackage.w11;
import defpackage.zr0;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.network.WhiteLabelsLoader;
import net.metaquotes.metatrader4.terminal.TerminalServers;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class AboutFragment extends jc implements View.OnClickListener, View.OnTouchListener, AdapterView.OnItemClickListener {
    public static final b I0 = new b(null);
    private static final int[] J0 = {R.string.rate, R.string.try_mt5, R.string.try_economic_calendar, R.string.contact_developer};
    private final Timer G0 = new Timer();
    private c H0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class a extends BaseAdapter {
        public a() {
        }

        public final View a(int i, ViewGroup viewGroup) {
            v11.e(viewGroup, "parent");
            Context context = viewGroup.getContext();
            if (i == 0) {
                return AboutFragment.this.K2(context);
            }
            if (i == 1) {
                View inflate = View.inflate(context, R.layout.record_about_rating, null);
                v11.d(inflate, "inflate(...)");
                return inflate;
            }
            View inflate2 = View.inflate(context, R.layout.record_about_row, null);
            v11.d(inflate2, "inflate(...)");
            TextView textView = (TextView) inflate2.findViewById(R.id.title);
            int i2 = AboutFragment.J0[i - 1];
            if (i2 != R.string.try_mt5 && i2 != R.string.try_economic_calendar) {
                textView.setText(i2);
                return inflate2;
            }
            String str = AboutFragment.this.o0(i2) + "  *";
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.setSpan(new ImageSpan(context, R.drawable.ic_ads_shield, 1), str.length() - 1, str.length(), 33);
            textView.setText(spannableStringBuilder);
            return inflate2;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return 5;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            v11.e(viewGroup, "parent");
            return a(i, viewGroup);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class c extends TimerTask {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends mk2 implements zr0 {
            int q;

            a(n70 n70Var) {
                super(2, n70Var);
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((a) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                return new a(n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                Object c = w11.c();
                int i = this.q;
                if (i == 0) {
                    g52.b(obj);
                    WhiteLabelsLoader whiteLabelsLoader = new WhiteLabelsLoader();
                    Set y = TerminalServers.y();
                    v11.d(y, "getActual(...)");
                    this.q = 1;
                    if (whiteLabelsLoader.f(y, true, this) == c) {
                        return c;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g52.b(obj);
                }
                return qu2.a;
            }
        }

        public c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Vibrator vibrator;
            Context R1 = AboutFragment.this.R1();
            if (R1 == null || (vibrator = (Vibrator) R1.getSystemService("vibrator")) == null) {
                return;
            }
            vibrator.vibrate(new long[]{0, 100, 100, 100, 100, 200}, -1);
            Settings.p("Labels.LastUpdateTime", 0L);
            Settings.m("Preferential.LoadInternal", true);
            AboutFragment.this.H0 = null;
            oh.b(q61.a(AboutFragment.this), null, null, new a(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View K2(Context context) {
        View inflate = View.inflate(context, R.layout.record_about_header, null);
        TextView textView = (TextView) inflate.findViewById(R.id.build);
        if (textView != null) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            int buildVersion = r0 != null ? r0.getBuildVersion() : 0;
            qi2 qi2Var = qi2.a;
            String format = String.format(Locale.ENGLISH, "Build: %1$d", Arrays.copyOf(new Object[]{Integer.valueOf(buildVersion)}, 1));
            v11.d(format, "format(...)");
            textView.setText(format);
        }
        View findViewById = inflate.findViewById(R.id.logo);
        if (findViewById != null) {
            findViewById.setOnTouchListener(this);
        }
        v11.b(inflate);
        return inflate;
    }

    private final void L2() {
        NavHostFragment.t0.a(this).J(R.id.nav_contact_dev);
    }

    private final void M2() {
        String packageName = Q1().getPackageName();
        if (packageName == null || packageName.length() == 0) {
            return;
        }
        try {
            f2(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName)));
        } catch (ActivityNotFoundException unused) {
            Journal.add("Android", "Unable to open market application");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        v11.e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_about, viewGroup, false);
        v11.d(inflate, "inflate(...)");
        return inflate;
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        c cVar = this.H0;
        if (cVar != null) {
            v11.b(cVar);
            cVar.cancel();
        }
        this.G0.purge();
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        z2(R.string.menu_about);
        B2();
        if (of1.j()) {
            return;
        }
        Q1().setRequestedOrientation(1);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        v11.e(view, "view");
        super.n1(view, bundle);
        ListView listView = (ListView) view.findViewById(R.id.content_list);
        if (listView != null) {
            listView.setAdapter((ListAdapter) new a());
            listView.setOnItemClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        v11.e(view, "view");
        view.getId();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        if (i == 1) {
            M2();
            return;
        }
        if (i == 2) {
            ar2.g(H());
        } else if (i == 3) {
            ar2.h(H());
        } else {
            if (i != 4) {
                return;
            }
            L2();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        c cVar;
        v11.e(motionEvent, "motionEvent");
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            if (this.H0 != null) {
                return false;
            }
            c cVar2 = new c();
            this.H0 = cVar2;
            this.G0.schedule(cVar2, 3000L);
            return true;
        }
        if (action != 1 || (cVar = this.H0) == null) {
            return false;
        }
        v11.b(cVar);
        cVar.cancel();
        this.H0 = null;
        return true;
    }
}
