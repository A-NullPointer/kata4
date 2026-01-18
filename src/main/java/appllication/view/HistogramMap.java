package appllication.view;

import java.util.Iterator;
import java.util.Map;

public class HistogramMap implements Iterable<Object> {
    private final String title;
    private final String xLabel;
    private final String yLabel;
    private final String legend;
    private final Map<?, Long> data;

    public HistogramMap(String title, String xLabel, String yLabel, String legend, Map<?, Long> data) {
        this.title = title;
        this.xLabel = xLabel;
        this.yLabel = yLabel;
        this.legend = legend;
        this.data = data;
    }

    public String title() {
        return title;
    }

    public String x() {
        return xLabel;
    }

    public String y() {
        return yLabel;
    }

    public String legend() {
        return legend;
    }

    public long count(Object key) {
        return data.getOrDefault(key, 0L);
    }

    public Map<?, Long> data() {
        return data;
    }

    @Override
    public Iterator<Object> iterator() {
        return (Iterator<Object>) data.keySet().iterator();
    }
}
