package com.example.demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

public class OrdenarServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String[] numerosStr = request.getParameterValues("numero");
        if (numerosStr == null || numerosStr.length == 0) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "No se recibieron números");
            return;
        }
        int[] numeros = new int[numerosStr.length];
        try {
            for (int i = 0; i < numerosStr.length; i++) {
                numeros[i] = Integer.parseInt(numerosStr[i]);
            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Formato inválido de número");
            return;
        }

        Arrays.sort(numeros);

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<html><head><title>Números Ordenados</title>");
            writeAnimatedBackground(out);
            out.println("</head><body>");
            out.println("<div class='container'>");
            out.println("<h1>Números Ordenados</h1><ul>");
            for (int num : numeros) {
                out.println("<li>" + num + "</li>");
            }
            out.println("</ul>");
            out.println("<a href='/index.html'>Volver</a>");
            out.println("</div></body></html>");
        }
    }

    private void writeAnimatedBackground(PrintWriter out) {
        out.println("<style>");
        out.println("  @import url('https://fonts.googleapis.com/css2?family=Orbitron:wght@500&display=swap');");
        out.println("  html, body { margin:0; padding:0; height:100%; background: radial-gradient(ellipse at center, #02021f 0%, #000011 100%); font-family: 'Orbitron', sans-serif; color: #00fff7; overflow: hidden; display:flex; justify-content:center; align-items:center; text-align:center; }");
        out.println("  #canvas { position: fixed; top:0; left:0; width:100vw; height:100vh; filter: url('#shadowed-goo'); z-index:0; }");
        out.println("  svg { display: none; }");
        out.println("  .container { position: relative; z-index: 1; max-width: 320px; width: 90vw; background: rgba(0,31,59,0.9); border-radius: 16px; padding: 20px 20px;");
        out.println("    box-shadow: 0 0 10px #00fff7, 0 0 20px #00e5f7, 0 0 30px #00b7de, inset 0 0 10px #00fff7;");
        out.println("    border: 3px solid;");
        out.println("    border-image: linear-gradient(45deg, #00fff7, #0ee3f6, #00b7de, #00fff7) 1;");
        out.println("    animation: borderGlow 3s ease-in-out infinite alternate;");
        out.println("  }");
        out.println("  @keyframes borderGlow {");
        out.println("    0% { border-image: linear-gradient(45deg, #00fff7, #0ee3f6, #00b7de, #00fff7) 1;");
        out.println("         box-shadow: 0 0 10px #00fff7, 0 0 20px #00e5f7, 0 0 30px #00b7de, inset 0 0 10px #00fff7; }");
        out.println("    100% { border-image: linear-gradient(135deg, #00b7de, #0ee3f6, #00fff7, #0ee3f6) 1;");
        out.println("          box-shadow: 0 0 20px #00b7de, 0 0 40px #0ee3f6, 0 0 50px #00fff7, inset 0 0 20px #00b7de; }");
        out.println("  }");
        out.println("  h1, h2 { margin: 0 0 20px; font-weight: 900; letter-spacing: 2px;");
        out.println("    text-shadow: 0 0 6px #00fff7, 0 0 14px #00fff7, 0 0 22px #00b7de;");
        out.println("    text-transform: uppercase; font-size: 1.6rem;");
        out.println("  }");
        out.println("</style>");

        out.println("<canvas id='canvas'></canvas>");
        out.println("<svg xmlns='http://www.w3.org/2000/svg' version='1.1'><defs><filter id='shadowed-goo'>");
        out.println("  <feGaussianBlur in='SourceGraphic' result='blur' stdDeviation='10' />");
        out.println("  <feColorMatrix in='blur' mode='matrix' values='1 0 0 0 0  0 1 0 0 0  0 0 1 0 0  0 0 0 18 -7' result='goo' />");
        out.println("  <feGaussianBlur in='goo' stdDeviation='3' result='shadow' />");
        out.println("  <feColorMatrix in='shadow' mode='matrix' values='0 0 0 0 0  0 0 0 0 0  0 0 0 0 0  0 0 0 1 -0.2' result='shadow' />");
        out.println("  <feOffset in='shadow' dx='1' dy='1' result='shadow' />");
        out.println("  <feBlend in2='shadow' in='goo' result='goo' />");
        out.println("  <feBlend in2='goo' in='SourceGraphic' result='mix' />");
        out.println("</filter></defs></svg>");

        out.println("<script>");
        out.println("const TWO_PI = Math.PI * 2;");
        out.println("class Application {");
        out.println("  constructor() {");
        out.println("    this.canvas = document.getElementById('canvas');");
        out.println("    this.context = this.canvas.getContext('2d');");
        out.println("    this.resizeCanvas();");
        out.println("    window.addEventListener('resize', () => this.resizeCanvas(), false);");
        out.println("  }");
        out.println("  resizeCanvas() {");
        out.println("    this.width = this.canvas.width = window.innerWidth;");
        out.println("    this.height = this.canvas.height = window.innerHeight;");
        out.println("    this.center = { x: this.width / 2, y: this.height / 2 };");
        out.println("    this.circleContainers = [];");
        out.println("    this.initializeCircleContainers();");
        out.println("  }");
        out.println("  initializeCircleContainers() {");
        out.println("    for (let x = 0; x < this.width + 100; x += 100) {");
        out.println("      for (let y = 0; y < this.height + 100; y += 100) {");
        out.println("        let circleContainer = new CircleContainer(this.context, x, y);");
        out.println("        circleContainer.initializeCircles();");
        out.println("        this.circleContainers.push(circleContainer);");
        out.println("      }");
        out.println("    }");
        out.println("  }");
        out.println("  update() { this.circleContainers.forEach(container => container.update()); }");
        out.println("  render() {");
        out.println("    this.context.clearRect(0, 0, this.width, this.height);");
        out.println("    this.circleContainers.forEach(container => container.render(this.context));");
        out.println("  }");
        out.println("  loop() {");
        out.println("    this.update();");
        out.println("    this.render();");
        out.println("    window.requestAnimationFrame(() => this.loop());");
        out.println("  }");
        out.println("}");
        out.println("class CircleContainer {");
        out.println("  constructor(context, x, y) {");
        out.println("    this.context = context;");
        out.println("    this.position = { x, y };");
        out.println("    this.numberOfCircles = 19;");
        out.println("    this.circles = [];");
        out.println("    this.baseRadius = 20;");
        out.println("    this.bounceRadius = 150;");
        out.println("    this.singleSlice = TWO_PI / this.numberOfCircles;");
        out.println("  }");
        out.println("  initializeCircles() {");
        out.println("    for(let i=0; i<this.numberOfCircles; i++) {");
        out.println("      this.circles.push(new Circle(this.position.x, this.position.y + Math.random(), this.baseRadius, this.bounceRadius, i * this.singleSlice));");
        out.println("    }");
        out.println("  }");
        out.println("  update() { this.circles.forEach(circle => circle.update()); }");
        out.println("  render() { this.circles.forEach(circle => circle.render(this.context)); }");
        out.println("}");
        out.println("class Circle {");
        out.println("  constructor(x, y, baseRadius, bounceRadius, angleCircle) {");
        out.println("    this.basePosition = { x, y };");
        out.println("    this.position = { x, y };");
        out.println("    this.speed = 0.01;");
        out.println("    this.baseSize = 10;");
        out.println("    this.size = 10;");
        out.println("    this.angle = (x + y);");
        out.println("    this.baseRadius = baseRadius;");
        out.println("    this.bounceRadius = bounceRadius;");
        out.println("    this.angleCircle = angleCircle;");
        out.println("  }");
        out.println("  update() {");
        out.println("    this.position.x = this.basePosition.x + Math.cos(this.angleCircle) * (Math.sin(this.angle + this.angleCircle) * this.bounceRadius + this.baseRadius);");
        out.println("    this.position.y = this.basePosition.y + Math.sin(this.angleCircle) * (Math.sin(this.angle + this.angleCircle) * this.bounceRadius + this.baseRadius);");
        out.println("    this.size = Math.cos(this.angle) * 8 + this.baseSize;");
        out.println("    this.angle += this.speed;");
        out.println("  }");
        out.println("  render(context) {");
        out.println("    context.fillStyle = `hsl(195, 100%, ${this.size * 4}%)`;");
        out.println("    context.beginPath();");
        out.println("    context.arc(this.position.x, this.position.y, this.size, 0, TWO_PI);");
        out.println("    context.fill();");
        out.println("  }");
        out.println("}");
        out.println("window.onload = function() {");
        out.println("  const app = new Application();");
        out.println("  app.loop();");
        out.println("};");
        out.println("</script>");
    }
}
