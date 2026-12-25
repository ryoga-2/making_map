'use strict';
console.log('app.js 読み込み開始');

//ツールチップ
$(function (){
$(".icon-grid button").on("mouseover",function(){
$(this).next(".icon-tooltip").stop(true,true).fadeIn(60);
}).on("mouseout",function(){
$(this).next(".icon-tooltip").stop(true,true).fadeOut(60);
}).on("mousemove",function(e){
$(this).next(".icon-tooltip").css({
"top":e.clientY+3+"px",
"left":e.clientX+3+"px"
});
});
});

const myCanvas =new fabric.Canvas('c',{
isDrawingMode:true
});

function pointsToCubicBezierPath(points, tension = 0.5) {
if(points.length <2) return '';
let path = 'M ${points[0].x} ${points[0].y}';

for (let i=0; i < points.length - 1; i++) {
const p0 = i === 0 ? points[0] : points[i-1];
const p1 = points[i];
const p2 = points[i+1];
const p3 = i + 2<points.length ? points[i+2]:p2;

const cp1x = p1.x+((p2.x-p0.x)/6)*tension*2;
const cp1y = p1.y+((p2.y-p0.y)/6)*tension*2;
const cp2x = p2.x+((p3.x-p1.x)/6)*tension*2;
const cp2y = p2.y+((p3.y-p1.y)/6)*tension*2;

path +='C ${cp1x} ${cp1y}, ${cp2x} ${cp2y}, ${p2.x} ${p2.y} ';

}
return path;
};


