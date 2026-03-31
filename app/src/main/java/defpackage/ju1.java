package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.types.NewsCategory;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ju1 extends BaseAdapter implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    private static int p = 9;
    private LayoutInflater m;
    private final ArrayList n = new ArrayList();
    private int o = 0;

    public ju1(Context context) {
        if (context == null) {
            return;
        }
        this.m = (LayoutInflater) context.getSystemService("layout_inflater");
        d(context);
        notifyDataSetChanged();
    }

    private void d(Context context) {
        Configuration configuration;
        Locale locale;
        Resources resources = context.getResources();
        p = 9;
        if (resources == null || (configuration = resources.getConfiguration()) == null || (locale = configuration.locale) == null) {
            return;
        }
        p = fd1.g(fd1.f(locale));
    }

    public List a() {
        return this.n;
    }

    public int c() {
        return this.o;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.n.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return (i < 0 || i >= this.n.size()) ? new NewsCategory() : this.n.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        NewsCategory newsCategory = (NewsCategory) getItem(i);
        if (view == null) {
            view = this.m.inflate(R.layout.record_news_category, viewGroup, false);
        }
        if (newsCategory == null) {
            return view;
        }
        TextView textView = (TextView) view.findViewById(R.id.category_name);
        if (textView != null) {
            if (newsCategory.name.isEmpty()) {
                textView.setText(R.string.no_category);
            } else {
                textView.setText(newsCategory.name);
            }
        }
        TextView textView2 = (TextView) view.findViewById(R.id.news_count);
        if (textView2 != null) {
            textView2.setText(String.valueOf(newsCategory.count));
        }
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.category_visible);
        if (checkBox != null) {
            checkBox.setOnCheckedChangeListener(this);
            checkBox.setTag(newsCategory);
            checkBox.setChecked(newsCategory.isVisible);
        }
        view.setTag(Integer.valueOf(i));
        view.setOnClickListener(this);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a r0 = a.r0();
        if (r0 != null) {
            this.n.clear();
            r0.newsGetCategories(p, this.n);
            ArrayList arrayList = this.n;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                this.o += ((NewsCategory) obj).count;
            }
            Collections.sort(this.n);
        }
        super.notifyDataSetChanged();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        NewsCategory newsCategory = (NewsCategory) compoundButton.getTag();
        if (newsCategory != null) {
            newsCategory.isVisible = z;
        }
        super.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NewsCategory newsCategory = (NewsCategory) getItem(((Integer) view.getTag()).intValue());
        if (newsCategory != null) {
            newsCategory.isVisible = !newsCategory.isVisible;
        }
        super.notifyDataSetChanged();
    }
}
