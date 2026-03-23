package net.metaquotes.metatrader4.ui.mail;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import defpackage.e62;
import defpackage.fb;
import defpackage.nc;
import defpackage.of1;
import defpackage.sy1;
import defpackage.u10;
import defpackage.ug1;
import defpackage.yj0;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.TimeZone;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.MailMessage;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.common.EmptyDataStub;
import net.metaquotes.metatrader4.ui.mail.MailListFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class MailListFragment extends net.metaquotes.metatrader4.ui.mail.b implements AdapterView.OnItemClickListener {
    private static final SimpleDateFormat T0 = new SimpleDateFormat("HH:mm");
    private static final SimpleDateFormat U0 = new SimpleDateFormat("dd MMM yyyy");
    private c N0;
    private final Handler O0;
    private int P0;
    e62 Q0;
    private ListView R0;
    private final sy1 S0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements sy1 {
        a() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            if (MailListFragment.this.N0 != null) {
                MailListFragment.this.N0.notifyDataSetChanged();
            }
            MailListFragment.this.W2();
            MailListFragment.this.u2();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class b extends Drawable {
        private static final Rect e = new Rect();
        private static final Rect f = new Rect();
        private final Paint a;
        private final int b;
        private final int c;
        private final Bitmap d;

        public b(Bitmap bitmap) {
            Paint paint = new Paint();
            this.a = paint;
            paint.setAntiAlias(true);
            this.d = bitmap;
            if (bitmap != null) {
                this.b = bitmap.getWidth();
                this.c = bitmap.getHeight();
            } else {
                int b = (int) of1.b(48.0f);
                this.b = b;
                this.c = b;
            }
            setBounds(0, 0, this.b, this.c);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            int intrinsicWidth = getIntrinsicWidth() / 2;
            int intrinsicHeight = getIntrinsicHeight() / 2;
            if (this.d != null) {
                int min = (int) (Math.min(getIntrinsicWidth(), getIntrinsicHeight()) / 1.44d);
                Rect rect = e;
                rect.set(0, 0, this.d.getWidth(), this.d.getHeight());
                Rect rect2 = f;
                int i = min / 2;
                rect2.set(intrinsicWidth - i, intrinsicHeight - i, (intrinsicWidth + min) - i, (intrinsicHeight + min) - i);
                canvas.drawBitmap(this.d, rect, rect2, this.a);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.c;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return this.b;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.a.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.a.setColorFilter(colorFilter);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class c extends BaseAdapter {
        private LayoutInflater m;
        private long n = -1;
        private int o = 0;
        private ServerRecord p;

        public c(Context context) {
            if (context == null) {
                return;
            }
            this.m = (LayoutInflater) context.getSystemService("layout_inflater");
            notifyDataSetChanged();
        }

        private void d(TextView textView, long j) {
            if (textView == null) {
                return;
            }
            if (j == 0) {
                textView.setText((CharSequence) null);
                return;
            }
            textView.setText(System.currentTimeMillis() - j < 86400000 ? MailListFragment.T0.format(new Date(j)) : MailListFragment.U0.format(new Date(j)));
            if (MailListFragment.this.I2()) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }

        public long a() {
            return this.n;
        }

        public void c(long j) {
            this.n = j;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.o;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            MailMessage mailViewGet = r0 != null ? r0.mailViewGet(i) : null;
            return mailViewGet == null ? new MailMessage() : mailViewGet;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            MailMessage mailMessage = (MailMessage) getItem(i);
            if (mailMessage == null) {
                return 0L;
            }
            return mailMessage.a;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            MailMessage mailMessage = (MailMessage) getItem(i);
            if (view == null) {
                view = this.m.inflate(R.layout.record_mail_message, viewGroup, false);
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.icon);
            TextView textView = (TextView) view.findViewById(R.id.name);
            TextView textView2 = (TextView) view.findViewById(R.id.last_message);
            TextView textView3 = (TextView) view.findViewById(R.id.time);
            if (mailMessage != null) {
                if (textView != null) {
                    textView.setText(mailMessage.c);
                    textView.setTypeface(null, !mailMessage.h ? 1 : 0);
                }
                if (textView2 != null) {
                    String str = mailMessage.b;
                    if (str != null) {
                        textView2.setText(str.trim());
                        textView2.setTypeface(null, !mailMessage.h ? 1 : 0);
                    } else {
                        textView2.setText((CharSequence) null);
                    }
                }
                if (imageView != null) {
                    ServerRecord serverRecord = this.p;
                    if (serverRecord != null && (TextUtils.equals(serverRecord.n, mailMessage.c) || TextUtils.equals(this.p.m, mailMessage.c))) {
                        Bitmap D = ug1.D(this.p, true);
                        if (D == null) {
                            D = BitmapFactory.decodeResource(MailListFragment.this.i0(), R.drawable.ic_server_default);
                        }
                        imageView.setImageDrawable(new b(D));
                    } else if (mailMessage.a()) {
                        imageView.setImageDrawable(new b(BitmapFactory.decodeResource(MailListFragment.this.i0(), R.drawable.ic_logo_small_version)));
                    } else {
                        String str2 = mailMessage.c;
                        if (str2 != null && str2.length() >= 1) {
                            str2 = str2.substring(0, 1);
                        }
                        imageView.setImageDrawable(new fb(view.getContext(), str2, mailMessage.c));
                    }
                }
                d(textView3, mailMessage.g);
                CheckBox checkBox = (CheckBox) view.findViewById(R.id.delete_checkbox);
                if (checkBox != null) {
                    if (!MailListFragment.this.I2()) {
                        checkBox.setVisibility(8);
                        return view;
                    }
                    checkBox.setVisibility(0);
                    checkBox.setChecked(((nc) MailListFragment.this).G0.contains(Long.valueOf(mailMessage.a)));
                }
            }
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null) {
                this.p = r0.seversGetForAccount(r0.h());
                this.o = r0.mailTotal();
            } else {
                this.p = null;
                this.o = 0;
            }
            super.notifyDataSetChanged();
        }
    }

    public MailListFragment() {
        super(2);
        this.P0 = -1;
        this.S0 = new a();
        this.O0 = new Handler();
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        T0.setTimeZone(timeZone);
        U0.setTimeZone(timeZone);
    }

    private void V2(int i) {
        MailMessage mailMessage;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || (mailMessage = (MailMessage) this.N0.getItem(i)) == null) {
            return;
        }
        long a2 = this.N0.a();
        long j = mailMessage.a;
        if (a2 == j) {
            return;
        }
        r0.setReaded(j);
        if (of1.j()) {
            this.N0.c(mailMessage.a);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("MailId", mailMessage.a);
        bundle.putInt("ListPosition", i);
        this.Q0.d(of1.j() ? R.id.content_right : R.id.content, R.id.nav_view_mail, bundle);
        this.O0.postDelayed(new Runnable() { // from class: cb1
            @Override // java.lang.Runnable
            public final void run() {
                MailListFragment.this.U2();
            }
        }, 500L);
    }

    @Override // defpackage.nc
    public void H2() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || this.N0 == null) {
            return;
        }
        if (this.G0.size() == this.N0.getCount()) {
            r0.mailDeleteAll();
            if (of1.j()) {
                this.Q0.d(R.id.content_right, R.id.nav_chart, null);
            }
        } else {
            Iterator it = this.G0.iterator();
            while (it.hasNext()) {
                r0.mailDelete(((Long) it.next()).longValue());
            }
        }
        if (this.G0.contains(Long.valueOf(this.N0.a()))) {
            V2(0);
        }
        this.G0.clear();
        U2();
        W2();
        N2(false);
    }

    @Override // defpackage.nc
    protected boolean J2() {
        return this.N0.getCount() != this.G0.size();
    }

    @Override // defpackage.nc
    protected void L2() {
        c cVar = this.N0;
        if (cVar == null || cVar.getCount() == 0) {
            return;
        }
        if (J2()) {
            for (int i = 0; i < this.N0.getCount(); i++) {
                this.G0.add(Long.valueOf(this.N0.getItemId(i)));
            }
        } else {
            this.G0.clear();
        }
        this.N0.notifyDataSetChanged();
    }

    @Override // defpackage.nc
    protected boolean N2(boolean z) {
        if (!super.N2(z)) {
            return false;
        }
        this.G0.clear();
        c cVar = this.N0;
        if (cVar == null) {
            return true;
        }
        cVar.notifyDataSetChanged();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_mails_list, viewGroup, false);
    }

    public final void U2() {
        c cVar = this.N0;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
        }
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        ListView listView = this.R0;
        if (listView != null) {
            j2(listView);
        }
    }

    public void W2() {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        ViewFlipper viewFlipper = (ViewFlipper) s0.findViewById(R.id.view_flipper);
        EmptyDataStub emptyDataStub = (EmptyDataStub) s0.findViewById(R.id.empty_data_stub);
        c cVar = this.N0;
        int i = (cVar == null || cVar.getCount() <= 0) ? 0 : 1;
        if (i == 0) {
            emptyDataStub.h(EmptyDataStub.a.t);
        } else {
            emptyDataStub.g();
        }
        viewFlipper.setDisplayedChild(i);
        if (i == 0) {
            this.P0 = -1;
        } else if (this.P0 == -1) {
            this.P0 = 0;
        }
    }

    @Override // defpackage.nc, androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem == null || this.N0 == null) {
            return super.c1(menuItem);
        }
        if (menuItem.getItemId() != R.id.menu_mail_add) {
            return super.c1(menuItem);
        }
        this.N0.c(-1L);
        this.N0.notifyDataSetChanged();
        this.Q0.d(of1.j() ? R.id.content_right : R.id.content, R.id.nav_send_mail, null);
        return true;
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        B2();
        z2(R.string.menu_mail);
        c cVar = this.N0;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
            W2();
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.e((short) 11, this.S0);
        }
        if (of1.j()) {
            c cVar2 = this.N0;
            MailMessage mailMessage = (cVar2 == null || cVar2.getCount() <= 0) ? null : (MailMessage) this.N0.getItem(this.P0);
            Bundle bundle = new Bundle();
            bundle.putLong("MailId", mailMessage == null ? -1L : mailMessage.a);
            bundle.putInt("ListPosition", this.P0);
            this.Q0.d(R.id.content_right, R.id.nav_view_mail, bundle);
        }
    }

    @Override // defpackage.nc, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        c cVar = this.N0;
        if (cVar != null) {
            cVar.c(-2147483648L);
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.f((short) 11, this.S0);
        }
    }

    @Override // defpackage.nc, defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        ListView listView = (ListView) view.findViewById(R.id.content_list);
        this.R0 = listView;
        if (listView != null) {
            c cVar = new c(N());
            this.N0 = cVar;
            this.R0.setAdapter((ListAdapter) cVar);
            O1(this.R0);
            this.R0.setOnItemClickListener(this);
        }
        W2();
        yj0.b.MAIL.b();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        MailMessage mailMessage;
        if (net.metaquotes.metatrader4.terminal.a.r0() == null || (mailMessage = (MailMessage) this.N0.getItem(i)) == null) {
            return;
        }
        if (I2()) {
            super.K2(mailMessage.a);
            this.N0.notifyDataSetChanged();
        } else {
            this.P0 = i;
            V2(i);
        }
    }

    @Override // defpackage.nc, defpackage.jc
    public void w2(Menu menu, MenuInflater menuInflater) {
        c cVar = this.N0;
        if (cVar != null && cVar.getCount() != 0) {
            super.w2(menu, menuInflater);
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        boolean z = false;
        MenuItem add = menu.add(0, R.id.menu_mail_add, 0, R.string.mail_create);
        add.setIcon(new u10(N()).d(R.drawable.ic_create_mail));
        if (r0 != null && r0.mailIsMailEnabled()) {
            z = true;
        }
        add.setEnabled(z);
        add.setShowAsAction(2);
    }
}
