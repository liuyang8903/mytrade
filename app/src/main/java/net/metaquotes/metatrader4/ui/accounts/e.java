package net.metaquotes.metatrader4.ui.accounts;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import defpackage.c03;
import defpackage.t13;
import defpackage.vm1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IllegalFormatException;
import java.util.Vector;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.accounts.s;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class e extends BaseAdapter implements View.OnClickListener, View.OnLongClickListener {
    private static final Comparator r = new a();
    private WeakReference m;
    private Vector n = new Vector();
    private Vector o = new Vector();
    private final Context p;
    private s.b q;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AccountRecord accountRecord, AccountRecord accountRecord2) {
            return (int) (accountRecord2.p - accountRecord.p);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        void k(AccountRecord accountRecord);

        void m(AccountRecord accountRecord);

        void x(AccountRecord accountRecord);
    }

    public e(Context context, s.b bVar) {
        this.p = context;
        this.q = bVar;
    }

    private boolean d(AccountRecord accountRecord, long j, ServerRecord serverRecord) {
        return accountRecord.n == j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(ServerRecord serverRecord, String str, View view) {
        s.b bVar = this.q;
        if (bVar != null) {
            if (serverRecord != null) {
                str = serverRecord.m;
            }
            bVar.w(str);
        }
    }

    public void c() {
        t13.a();
        ArrayList arrayList = new ArrayList();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        this.n.clear();
        this.o.clear();
        if (r0 != null && r0.accountsGet(arrayList)) {
            long h = r0.h();
            ServerRecord seversGetForAccount = r0.seversGetForAccount(h);
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList, r);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                AccountRecord accountRecord = (AccountRecord) obj;
                if (accountRecord != null && !d(accountRecord, h, seversGetForAccount)) {
                    this.n.add(accountRecord);
                    this.o.add(null);
                }
            }
        }
        super.notifyDataSetChanged();
    }

    public void g(b bVar) {
        this.m = new WeakReference(bVar);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.n.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.n.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater layoutInflater = (LayoutInflater) this.p.getSystemService("layout_inflater");
        if (view == null) {
            view = layoutInflater.inflate(R.layout.record_account, viewGroup, false);
        }
        AccountRecord accountRecord = (AccountRecord) this.n.get(i);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null && this.o.get(i) == null) {
            this.o.set(i, r0.seversGetForAccount(accountRecord.n));
        }
        final ServerRecord serverRecord = (ServerRecord) this.o.get(i);
        TextView textView = (TextView) view.findViewById(R.id.account_title);
        TextView textView2 = (TextView) view.findViewById(R.id.account_name);
        TextView textView3 = (TextView) view.findViewById(R.id.account_balance);
        TextView textView4 = (TextView) view.findViewById(R.id.account_currency);
        TextView textView5 = (TextView) view.findViewById(R.id.account_company);
        if (textView != null && textView2 != null && textView3 != null && textView4 != null) {
            textView.setText(accountRecord.n + ' ' + Character.toChars(8212) + ' ' + accountRecord.o);
            textView2.setText(accountRecord.m);
            final String str = serverRecord != null ? serverRecord.n : accountRecord.t;
            textView5.setText(str);
            textView5.setOnClickListener(new View.OnClickListener() { // from class: net.metaquotes.metatrader4.ui.accounts.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    e.this.f(serverRecord, str, view2);
                }
            });
            boolean z = true;
            if (accountRecord.p > 0) {
                textView3.setText(c03.i(accountRecord.x, accountRecord.v));
                try {
                    textView4.setText(this.p.getResources().getString(R.string.last_balance, accountRecord.u));
                } catch (NullPointerException | IllegalFormatException unused) {
                    textView4.setText(accountRecord.u);
                }
            } else {
                textView3.setText("");
                textView4.setText(accountRecord.u);
            }
            vm1.F((ImageView) view.findViewById(R.id.icon), (ServerRecord) this.o.get(i), true);
            View findViewById = view.findViewById(R.id.info);
            if (findViewById != null) {
                if (accountRecord.p == 0) {
                    findViewById.setVisibility(4);
                } else {
                    findViewById.setTag(Integer.valueOf(i));
                    findViewById.setOnClickListener(this);
                    findViewById.setVisibility(0);
                }
            }
            View findViewById2 = view.findViewById(R.id.card);
            if (findViewById2 != null) {
                findViewById2.setTag(Integer.valueOf(i));
                findViewById2.setOnClickListener(this);
                findViewById2.setOnLongClickListener(this);
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.account_mark);
            if (imageView != null) {
                if (accountRecord.q) {
                    imageView.setImageResource(R.drawable.ic_demo_account_mark);
                } else {
                    z = false;
                }
                imageView.setVisibility((accountRecord.p <= 0 || !z) ? 8 : 0);
            }
            ImageView imageView2 = (ImageView) view.findViewById(R.id.readonly_mark);
            if (imageView2 != null) {
                imageView2.setVisibility(accountRecord.r ? 0 : 8);
            }
        }
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer num;
        AccountRecord accountRecord;
        WeakReference weakReference;
        b bVar;
        if (view == null || (num = (Integer) view.getTag()) == null || (accountRecord = (AccountRecord) this.n.get(num.intValue())) == null || (weakReference = this.m) == null || (bVar = (b) weakReference.get()) == null) {
            return;
        }
        if (view.getId() != R.id.info) {
            bVar.k(accountRecord);
        } else {
            bVar.x(accountRecord);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        Integer num;
        AccountRecord accountRecord;
        WeakReference weakReference;
        b bVar;
        if (view == null || (num = (Integer) view.getTag()) == null || num.intValue() < 0 || num.intValue() >= this.n.size() || (accountRecord = (AccountRecord) this.n.get(num.intValue())) == null || (weakReference = this.m) == null || (bVar = (b) weakReference.get()) == null) {
            return false;
        }
        bVar.m(accountRecord);
        return true;
    }
}
