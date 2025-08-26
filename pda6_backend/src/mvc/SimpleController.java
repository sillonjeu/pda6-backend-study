package mvc;

public class SimpleController {

    // 시작점이 되어주는 메서드가 필요함
    public void run() {
        SimpleView simpleView = new SimpleView();
        SimpleModel simpleModel = new SimpleModel();
        String result = simpleModel.getData();
        simpleView.printData(result);
    }

}
