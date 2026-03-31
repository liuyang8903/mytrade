package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import defpackage.i80;
import defpackage.me2;
import defpackage.n92;
import defpackage.na2;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class z extends me2 implements View.OnClickListener {
    private final WeakHashMap A;
    private final int B;
    private boolean C;
    private int D;
    private ColorStateList E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private int K;
    private final SearchView x;
    private final SearchableInfo y;
    private final Context z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        public final TextView a;
        public final TextView b;
        public final ImageView c;
        public final ImageView d;
        public final ImageView e;

        public a(View view) {
            this.a = (TextView) view.findViewById(R.id.text1);
            this.b = (TextView) view.findViewById(R.id.text2);
            this.c = (ImageView) view.findViewById(R.id.icon1);
            this.d = (ImageView) view.findViewById(R.id.icon2);
            this.e = (ImageView) view.findViewById(na2.s);
        }
    }

    public z(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.C = false;
        this.D = 1;
        this.F = -1;
        this.G = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.x = searchView;
        this.y = searchableInfo;
        this.B = searchView.getSuggestionCommitIconResId();
        this.z = context;
        this.A = weakHashMap;
    }

    private void A(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    private void B(String str, Drawable drawable) {
        if (drawable != null) {
            this.A.put(str, drawable.getConstantState());
        }
    }

    private void C(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    private Drawable l(String str) {
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.A.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence m(CharSequence charSequence) {
        if (this.E == null) {
            TypedValue typedValue = new TypedValue();
            this.z.getTheme().resolveAttribute(n92.M, typedValue, true);
            this.E = this.z.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.E, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable n(ComponentName componentName) {
        PackageManager packageManager = this.z.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, ChatMessage.IS_IMAGE);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("SuggestionsAdapter", e.toString());
            return null;
        }
    }

    private Drawable o(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        if (!this.A.containsKey(flattenToShortString)) {
            Drawable n = n(componentName);
            this.A.put(flattenToShortString, n != null ? n.getConstantState() : null);
            return n;
        }
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.A.get(flattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.z.getResources());
    }

    public static String p(Cursor cursor, String str) {
        return x(cursor, cursor.getColumnIndex(str));
    }

    private Drawable q() {
        Drawable o = o(this.y.getSearchActivity());
        return o != null ? o : this.z.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable r(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return s(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream openInputStream = this.z.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable createFromStream = Drawable.createFromStream(openInputStream, null);
                try {
                    return createFromStream;
                } catch (IOException e) {
                    return createFromStream;
                }
            } finally {
                try {
                    openInputStream.close();
                } catch (IOException e2) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e2);
                }
            }
        } catch (FileNotFoundException e3) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e3.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e3.getMessage());
        return null;
    }

    private Drawable t(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.z.getPackageName() + "/" + parseInt;
            Drawable l = l(str2);
            if (l != null) {
                return l;
            }
            Drawable e = i80.e(this.z, parseInt);
            B(str2, e);
            return e;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable l2 = l(str);
            if (l2 != null) {
                return l2;
            }
            Drawable r = r(Uri.parse(str));
            B(str, r);
            return r;
        }
    }

    private Drawable u(Cursor cursor) {
        int i = this.I;
        if (i == -1) {
            return null;
        }
        Drawable t = t(cursor.getString(i));
        return t != null ? t : q();
    }

    private Drawable v(Cursor cursor) {
        int i = this.J;
        if (i == -1) {
            return null;
        }
        return t(cursor.getString(i));
    }

    private static String x(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    private void z(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    @Override // defpackage.pa0, qa0.a
    public void a(Cursor cursor) {
        if (this.C) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.a(cursor);
            if (cursor != null) {
                this.F = cursor.getColumnIndex("suggest_text_1");
                this.G = cursor.getColumnIndex("suggest_text_2");
                this.H = cursor.getColumnIndex("suggest_text_2_url");
                this.I = cursor.getColumnIndex("suggest_icon_1");
                this.J = cursor.getColumnIndex("suggest_icon_2");
                this.K = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    @Override // defpackage.pa0, qa0.a
    public CharSequence convertToString(Cursor cursor) {
        String p;
        String p2;
        if (cursor == null) {
            return null;
        }
        String p3 = p(cursor, "suggest_intent_query");
        if (p3 != null) {
            return p3;
        }
        if (this.y.shouldRewriteQueryFromData() && (p2 = p(cursor, "suggest_intent_data")) != null) {
            return p2;
        }
        if (!this.y.shouldRewriteQueryFromText() || (p = p(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return p;
    }

    @Override // qa0.a
    public Cursor d(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.x.getVisibility() == 0 && this.x.getWindowVisibility() == 0) {
            try {
                Cursor w = w(this.y, charSequence2, 50);
                if (w != null) {
                    w.getCount();
                    return w;
                }
            } catch (RuntimeException e) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
            }
        }
        return null;
    }

    @Override // defpackage.pa0
    public void f(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i = this.K;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (aVar.a != null) {
            A(aVar.a, x(cursor, this.F));
        }
        if (aVar.b != null) {
            String x = x(cursor, this.H);
            CharSequence m = x != null ? m(x) : x(cursor, this.G);
            if (TextUtils.isEmpty(m)) {
                TextView textView = aVar.a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.a.setMaxLines(1);
                }
            }
            A(aVar.b, m);
        }
        ImageView imageView = aVar.c;
        if (imageView != null) {
            z(imageView, u(cursor), 4);
        }
        ImageView imageView2 = aVar.d;
        if (imageView2 != null) {
            z(imageView2, v(cursor), 8);
        }
        int i3 = this.D;
        if (i3 != 2 && (i3 != 1 || (i2 & 1) == 0)) {
            aVar.e.setVisibility(8);
            return;
        }
        aVar.e.setVisibility(0);
        aVar.e.setTag(aVar.a.getText());
        aVar.e.setOnClickListener(this);
    }

    @Override // defpackage.pa0, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View h = h(this.z, c(), viewGroup);
            if (h != null) {
                ((a) h.getTag()).a.setText(e.toString());
            }
            return h;
        }
    }

    @Override // defpackage.pa0, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View i2 = i(this.z, c(), viewGroup);
            if (i2 != null) {
                ((a) i2.getTag()).a.setText(e.toString());
            }
            return i2;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // defpackage.me2, defpackage.pa0
    public View i(Context context, Cursor cursor, ViewGroup viewGroup) {
        View i = super.i(context, cursor, viewGroup);
        i.setTag(new a(i));
        ((ImageView) i.findViewById(na2.s)).setImageResource(this.B);
        return i;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        C(c());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        C(c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.x.S((CharSequence) tag);
        }
    }

    Drawable s(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.z.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    parseInt = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (parseInt != 0) {
                return resourcesForApplication.getDrawable(parseInt);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    Cursor w(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i > 0) {
            fragment.appendQueryParameter("limit", String.valueOf(i));
        }
        return this.z.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }

    public void y(int i) {
        this.D = i;
    }
}
