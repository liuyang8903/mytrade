package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class mn0 extends BaseAdapter {
    private static final int[] q = {0, 1};
    private final WeakReference m;
    private long n = 0;
    private boolean o = false;
    private View.OnClickListener p = null;

    public mn0(Context context) {
        this.m = new WeakReference(context);
    }

    private String a(int i) {
        Context context = (Context) this.m.get();
        return i != 0 ? i != 1 ? "" : context.getString(R.string.time_flag_specified) : context.getString(R.string.time_flag_gtc);
    }

    public void c(View.OnClickListener onClickListener) {
        if (this.p != onClickListener) {
            this.p = onClickListener;
            notifyDataSetChanged();
        }
    }

    public void d(long j) {
        this.n = j;
        notifyDataSetChanged();
    }

    public void f(boolean z) {
        if (this.o != z) {
            this.o = z;
            notifyDataSetChanged();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return q.length;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ((LayoutInflater) ((Context) this.m.get()).getSystemService("layout_inflater")).inflate(R.layout.record_param_spinner_dropdown, viewGroup, false);
        }
        int intValue = ((Integer) getItem(i)).intValue();
        TextView textView = (TextView) view.findViewById(R.id.param_title);
        if (textView != null) {
            textView.setText(a(intValue));
        }
        return view;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return Integer.valueOf(q[i]);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return q[i];
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        Context context = (Context) this.m.get();
        if (view == null) {
            view = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.record_expiration_type_spinner, viewGroup, false);
        }
        int intValue = ((Integer) getItem(i)).intValue();
        TextView textView = (TextView) view.findViewById(R.id.param_title);
        if (textView != null) {
            long j = this.n;
            if (j == 0) {
                textView.setText(a(intValue));
            } else if (intValue != 1) {
                textView.setText(a(intValue));
            } else {
                textView.setText(c03.e(j));
            }
        }
        View findViewById = view.findViewById(R.id.expiration_time_change);
        if (findViewById != null) {
            findViewById.setVisibility(this.o ? 0 : 8);
            findViewById.setOnClickListener(this.p);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.param_hint);
        if (textView2 != null) {
            textView2.setText(context.getResources().getString(R.string.expiration) + ":");
        }
        return view;
    }
}
