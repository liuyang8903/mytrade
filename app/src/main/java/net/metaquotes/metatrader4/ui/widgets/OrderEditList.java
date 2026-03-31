package net.metaquotes.metatrader4.ui.widgets;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class OrderEditList extends ListView {
    private int A;
    private boolean B;
    private final int m;
    private int n;
    private int o;
    private int p;
    private Bitmap q;
    private ImageView r;
    private WindowManager.LayoutParams s;
    private WindowManager t;
    private final Rect u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class a implements b {
        final b m;

        public a(b bVar) {
            this.m = bVar;
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return this.m.areAllItemsEnabled();
        }

        @Override // net.metaquotes.metatrader4.ui.widgets.OrderEditList.b
        public void b(int i, int i2) {
            this.m.b(i, i2);
        }

        @Override // net.metaquotes.metatrader4.ui.widgets.OrderEditList.b
        public void e(int i, int i2) {
            this.m.e(i, i2);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.m.getCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.m.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return this.m.getItemId(i);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i) {
            return this.m.getItemViewType(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = this.m.getView(i, view, viewGroup);
            if (view2 != null) {
                view2.setVisibility(i == OrderEditList.this.z ? 4 : 0);
            }
            return view2;
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return this.m.getViewTypeCount();
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            return this.m.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return this.m.isEmpty();
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.m.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.m.unregisterDataSetObserver(dataSetObserver);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b extends ListAdapter {
        void b(int i, int i2);

        void e(int i, int i2);
    }

    public OrderEditList(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.u = new Rect();
        this.z = -1;
        this.A = -1;
        this.B = true;
        this.m = ViewConfiguration.get(context).getScaledTouchSlop();
        d();
    }

    private void b(int i) {
        int i2 = this.w;
        if (i >= i2 / 3) {
            this.x = i2 / 3;
        }
        if (i <= (i2 * 2) / 3) {
            this.y = (i2 * 2) / 3;
        }
    }

    private int c(int i) {
        int scrollY = (i - this.o) + getScrollY();
        int f = f(0, scrollY);
        if (f >= 0) {
            if (f <= this.v) {
                return f + 1;
            }
        } else if (scrollY < 0) {
            return 0;
        }
        return f;
    }

    private void d() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.s = layoutParams;
        layoutParams.gravity = 51;
        layoutParams.height = -2;
        layoutParams.width = -2;
        layoutParams.flags = 408;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 0;
        this.t = (WindowManager) getContext().getSystemService("window");
    }

    private void e(int i) {
        WindowManager.LayoutParams layoutParams = this.s;
        layoutParams.y = (i - this.o) + this.p;
        this.t.updateViewLayout(this.r, layoutParams);
    }

    private int f(int i, int i2) {
        Rect rect = this.u;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            getChildAt(childCount).getHitRect(rect);
            if (rect.contains(i, i2)) {
                return childCount;
            }
        }
        return -1;
    }

    private void g(Bitmap bitmap, int i) {
        h();
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        WindowManager.LayoutParams layoutParams = this.s;
        layoutParams.x = iArr[0];
        layoutParams.y = (i - this.o) + this.p;
        ImageView imageView = new ImageView(getContext());
        imageView.setImageBitmap(bitmap);
        this.q = bitmap;
        this.r = imageView;
        this.t.addView(imageView, this.s);
    }

    private void h() {
        ImageView imageView = this.r;
        if (imageView != null) {
            imageView.setVisibility(4);
            this.r.setImageDrawable(null);
            this.t.removeView(this.r);
            this.r = null;
        }
        Bitmap bitmap = this.q;
        if (bitmap != null) {
            bitmap.recycle();
            this.q = null;
        }
        if (this.z != -1) {
            b bVar = (b) getAdapter();
            int i = this.v;
            bVar.b(i, this.z - i);
        }
        this.v = -1;
        this.z = -1;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int pointToPosition = pointToPosition(x, y);
            if (pointToPosition == -1) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            ViewGroup viewGroup = (ViewGroup) getChildAt(pointToPosition - getFirstVisiblePosition());
            if (viewGroup == null) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            this.o = y - viewGroup.getTop();
            this.p = ((int) motionEvent.getRawY()) - y;
            if (this.A == -1) {
                this.A = viewGroup.getMeasuredHeight();
            }
            View findViewById = viewGroup.findViewById(this.n);
            if (!this.B) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            if (findViewById.getLeft() < x && x < findViewById.getRight()) {
                viewGroup.setSelected(true);
                this.w = getHeight();
                viewGroup.setDrawingCacheEnabled(true);
                g(Bitmap.createBitmap(viewGroup.getDrawingCache()), y);
                viewGroup.setDrawingCacheEnabled(false);
                this.v = pointToPosition;
                this.z = getPositionForView(viewGroup);
                this.x = Math.min(y - this.m, this.w / 3);
                this.y = Math.max(y + this.m, (this.w * 2) / 3);
                viewGroup.setSelected(false);
                viewGroup.setVisibility(4);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0015, code lost:
    
        if (r0 != 3) goto L55;
     */
    @Override // android.widget.AbsListView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            android.widget.ImageView r0 = r7.r
            if (r0 != 0) goto L9
            boolean r8 = super.onTouchEvent(r8)
            return r8
        L9:
            int r0 = r8.getAction()
            r1 = 1
            r2 = 0
            if (r0 == r1) goto Lbc
            r3 = 2
            if (r0 == r3) goto L19
            r8 = 3
            if (r0 == r8) goto Lbc
            goto Lcf
        L19:
            float r8 = r8.getY()
            int r8 = (int) r8
            r7.e(r8)
            int r0 = r7.c(r8)
            if (r0 < 0) goto Lcf
            int r4 = r7.getChildCount()
            if (r0 >= r4) goto Lcf
            android.view.View r4 = r7.getChildAt(r0)
            int r5 = r7.getFirstVisiblePosition()
            int r0 = r0 + r5
            int r5 = r7.z
            if (r0 <= r5) goto L4b
            int r5 = r4.getTop()
            int r6 = r4.getMeasuredHeight()
            int r6 = r6 / r3
            int r5 = r5 + r6
            if (r5 <= r8) goto L4b
            if (r0 <= 0) goto L4b
            int r0 = r0 + (-1)
            goto L5d
        L4b:
            int r5 = r7.z
            if (r0 >= r5) goto L5d
            int r5 = r4.getTop()
            int r4 = r4.getMeasuredHeight()
            int r4 = r4 / r3
            int r5 = r5 + r4
            if (r5 >= r8) goto L5d
            int r0 = r0 + 1
        L5d:
            int r4 = r7.z
            if (r0 == r4) goto L6e
            android.widget.ListAdapter r4 = r7.getAdapter()
            net.metaquotes.metatrader4.ui.widgets.OrderEditList$b r4 = (net.metaquotes.metatrader4.ui.widgets.OrderEditList.b) r4
            int r5 = r7.z
            r4.e(r5, r0)
            r7.z = r0
        L6e:
            r7.b(r8)
            int r0 = r7.y
            if (r8 <= r0) goto L80
            int r4 = r7.w
            int r4 = r4 + r0
            int r4 = r4 / r3
            if (r8 <= r4) goto L7e
            r8 = 16
            goto L8d
        L7e:
            r8 = 4
            goto L8d
        L80:
            int r0 = r7.x
            if (r8 >= r0) goto L8c
            int r0 = r0 / r3
            if (r8 >= r0) goto L8a
            r8 = -16
            goto L8d
        L8a:
            r8 = -4
            goto L8d
        L8c:
            r8 = r2
        L8d:
            if (r8 == 0) goto Lcf
            int r0 = r7.w
            int r0 = r0 / r3
            int r0 = r7.pointToPosition(r2, r0)
            r4 = -1
            if (r0 != r4) goto La7
            int r0 = r7.w
            int r0 = r0 / r3
            int r3 = r7.getDividerHeight()
            int r0 = r0 + r3
            int r0 = r0 + 64
            int r0 = r7.pointToPosition(r2, r0)
        La7:
            int r2 = r7.getFirstVisiblePosition()
            int r2 = r0 - r2
            android.view.View r2 = r7.getChildAt(r2)
            if (r2 == 0) goto Lcf
            int r2 = r2.getTop()
            int r2 = r2 - r8
            r7.setSelectionFromTop(r0, r2)
            goto Lcf
        Lbc:
            int r8 = r7.z
            int r0 = r7.getFirstVisiblePosition()
            int r8 = r8 - r0
            android.view.View r8 = r7.getChildAt(r8)
            if (r8 == 0) goto Lcc
            r8.setVisibility(r2)
        Lcc:
            r7.h()
        Lcf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.widgets.OrderEditList.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDragEnabled(boolean z) {
        this.B = z;
    }

    public void setDragMarkId(int i) {
        this.n = i;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        try {
            super.setAdapter((ListAdapter) new a((b) listAdapter));
        } catch (ClassCastException unused) {
            throw new RuntimeException("Adapter should implements IOrderedListAdapter");
        }
    }

    public OrderEditList(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.u = new Rect();
        this.z = -1;
        this.A = -1;
        this.B = true;
        this.m = ViewConfiguration.get(context).getScaledTouchSlop();
        d();
    }
}
